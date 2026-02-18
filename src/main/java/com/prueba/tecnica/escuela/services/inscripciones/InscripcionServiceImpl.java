package com.prueba.tecnica.escuela.services.inscripciones;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.prueba.tecnica.escuela.dto.inscripciones.InscripcionRequest;
import com.prueba.tecnica.escuela.dto.inscripciones.InscripcionResponse;
import com.prueba.tecnica.escuela.entities.Alumno;
import com.prueba.tecnica.escuela.entities.Grupo;
import com.prueba.tecnica.escuela.entities.Inscripcion;
import com.prueba.tecnica.escuela.exceptions.EntidadRelacionadaException;
import com.prueba.tecnica.escuela.mappers.InscripcionMapper;
import com.prueba.tecnica.escuela.repositories.AlumnoRepository;
import com.prueba.tecnica.escuela.repositories.CalificacionRepository;
import com.prueba.tecnica.escuela.repositories.GrupoRepository;
import com.prueba.tecnica.escuela.repositories.InscripcionRepository;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@AllArgsConstructor
@Transactional
@Slf4j

public class InscripcionServiceImpl  implements InscripcionService{
	
	private final InscripcionRepository inscripcionRepository;
    private final AlumnoRepository alumnoRepository;
    private final GrupoRepository grupoRepository;
    private final CalificacionRepository calificacionRepository;
    private final InscripcionMapper inscripcionMapper;
	
	
			
	@Override
	@Transactional(readOnly = true)
	public List<InscripcionResponse> listar() {
		 log.info("Listado de todas las inscripciones solicitado");
	        return inscripcionRepository.findAll().stream()
	                .map(inscripcionMapper::entityToResponse).toList();
	}

	
	@Override
	@Transactional(readOnly = true)
	public InscripcionResponse obtenerPorId(Long id) {
		 return inscripcionMapper.entityToResponse(getInscripcionOrThrow(id));
	}
	
	

	@Override
	public InscripcionResponse registrar(InscripcionRequest request) {
		 log.info("Registrando nueva inscripción");

	        Alumno alumno = getAlumnoOrThrow(request.idAlumno());
	        Grupo grupo = getGrupoOrThrow(request.idGrupo());

	        validarUnicos(alumno.getId(), grupo.getId());

	        Inscripcion inscripcion = inscripcionRepository.save(inscripcionMapper
	                .requestToEntity(request, alumno, grupo));

	        log.info("Nueva inscripción registrada para el alumno: {} en el grupo del curso {}",
	                inscripcion.getAlumno().getNombre(), inscripcion.getGrupo().getCurso().getNombre());
	        return inscripcionMapper.entityToResponse(inscripcion);
	}

	
	
	@Override
	public InscripcionResponse actualizar(InscripcionRequest request, Long id) {
		Inscripcion inscripcion = getInscripcionOrThrow(id);
        log.info("Actualizando inscripción: {}", inscripcion);

        Alumno alumno = getAlumnoOrThrow(request.idAlumno());
        Grupo grupo = getGrupoOrThrow(request.idGrupo());

        if (cambioEnDatosInscripcion(inscripcion, alumno, grupo)) {
            validarUnicos(alumno.getId(), grupo.getId());
        }

        inscripcion.setAlumno(alumno);
        inscripcion.setGrupo(grupo);

        log.info("Inscripción actualizada con id {} para el alumno: {} en el grupo del curso {}",
                inscripcion.getId(), inscripcion.getAlumno().getNombre(),
                inscripcion.getGrupo().getCurso().getNombre());
        return inscripcionMapper.entityToResponse(inscripcion);
	}
	
	

	@Override
	public void eliminar(Long id) {
		  Inscripcion inscripcion = getInscripcionOrThrow(id);
	        log.info("Eliminando inscripción con id: {}", id);

	        if (calificacionRepository.existsByInscripcionId(id)) {
	            throw new EntidadRelacionadaException(
	                    "No se puede eliminar la Inscripción ya que tiene una Calificación asignada");
	        }

	        inscripcionRepository.delete(inscripcion);
	        log.info("Inscripción eliminada con id: {}", id);
		
	}
	
	
	
	//auxiliares 
	 private Inscripcion getInscripcionOrThrow(Long id) {
	        log.info("Buscando Inscripción con el id: {}", id);
	        return inscripcionRepository.findById(id).orElseThrow(() ->
	                new NoSuchElementException("Inscripción no encontrada con el id: " + id));
	    }


	    private void validarUnicos(Long alumnoId, Long grupoId) {
	        if(inscripcionRepository.existsByAlumnoIdAndGrupoId(alumnoId, grupoId)){
	            throw new IllegalArgumentException(
	                    "Ya existe una inscripción con esta combinación de alumno y grupo");
	        }
	    }

	    private Alumno getAlumnoOrThrow(Long id) {
	        log.info("Buscando Alumno con id: {}", id);
	        return alumnoRepository.findById(id).orElseThrow(() ->
	                new NoSuchElementException("Alumno no encontrado con el id: " + id));
	    }

	    private Grupo getGrupoOrThrow(Long id) {
	        log.info("Buscando Grupo con id: {}", id);
	        return grupoRepository.findById(id).orElseThrow(() ->
	                new NoSuchElementException("Grupo no encontrado con el id: " + id));
	    }

	    private boolean cambioEnDatosInscripcion(Inscripcion inscripcion, Alumno alumno, Grupo grupo) {
	        return !inscripcion.getAlumno().equals(alumno) || !inscripcion.getGrupo().equals(grupo);
	    }
	
	
	
	
	

}
