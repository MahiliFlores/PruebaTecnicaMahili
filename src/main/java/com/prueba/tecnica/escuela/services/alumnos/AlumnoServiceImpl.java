package com.prueba.tecnica.escuela.services.alumnos;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.prueba.tecnica.escuela.dto.alumnos.AlumnoRequest;
import com.prueba.tecnica.escuela.dto.alumnos.AlumnoResponse;
import com.prueba.tecnica.escuela.entities.Alumno;
import com.prueba.tecnica.escuela.exceptions.EntidadRelacionadaException;
import com.prueba.tecnica.escuela.mappers.AlumnoMapper;
import com.prueba.tecnica.escuela.repositories.AlumnoRepository;
import com.prueba.tecnica.escuela.repositories.InscripcionRepository;


import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;




@Service
@AllArgsConstructor
@Transactional
@Slf4j

public class AlumnoServiceImpl implements AlumnoService{
	
	
	 private final AlumnoRepository alumnoRepository;
	    private final InscripcionRepository inscripcionRepository;
	    private final AlumnoMapper alumnoMapper;

	

	@Override
	  @Transactional(readOnly = true)
	public List<AlumnoResponse> listar() {
		log.info("Listado de todos los alumnos solicitado");
        return alumnoRepository.findAll().stream()
                .map(alumnoMapper::entityToResponse).toList();
	}

	
	
	@Override
	 @Transactional(readOnly = true)
	public AlumnoResponse obtenerPorId(Long id) {
		return alumnoMapper.entityToResponse(getAlumnoOrThrow(id));
	}

	
	
	@Override
	public AlumnoResponse registrar(AlumnoRequest request) {
		 log.info("Registrando nuevo Alumno: {}", request.nombre());

	        String matricula = generarMatricula(
	                request.nombre(),
	                request.apellidoPaterno(),
	                request.apellidoMaterno());

	        String email = generarEmail(
	                request.nombre(),
	                request.apellidoPaterno(),
	                request.apellidoMaterno());

	        Alumno alumno = alumnoRepository.save(alumnoMapper.requestToEntity(request, matricula, email));
	        log.info("Nuevo Alumno registrado con matrícula: {}", matricula);

	        return alumnoMapper.entityToResponse(alumno);
	}

	
	
	@Override
	public AlumnoResponse actualizar(AlumnoRequest request, Long id) {
		Alumno alumno = getAlumnoOrThrow(id);
        log.info("Actualizando Alumno con id: {}", id);

        if (cambioEnDatosAlumno(request, alumno)) {
            alumno.setNombre(request.nombre());
            alumno.setApellidoPaterno(request.apellidoPaterno());
            alumno.setApellidoMaterno(request.apellidoMaterno());

            regenerarDatosAcademicosAlumno(alumno, request);
            log.info("Datos académicos regenerados para el Alumno con id: {}", id);
        }
        return alumnoMapper.entityToResponse(alumno);
	}

	
	
	@Override
	public void eliminar(Long id) {
		 Alumno alumno = getAlumnoOrThrow(id);
	        log.info("Eliminando Alumno con id: {}", id);

	        if (inscripcionRepository.existsByAlumnoId(id)) {
	            throw new EntidadRelacionadaException(
	                    "No se puede eliminar al Alumno ya que tiene inscripciones asignadas");
	        }

	        alumnoRepository.delete(alumno);
	        log.info("Alumno con id {} eliminado", id);
		
	}
	
	//Métodos auxiliares 
	  private Alumno getAlumnoOrThrow(Long id) {
	        log.info("Buscando Alumno con id: {}", id);
	        return alumnoRepository.findById(id).orElseThrow(() ->
	                new NoSuchElementException("Alumno no encontrado con el id: " + id));
	    }

	    private boolean cambioEnDatosAlumno(AlumnoRequest request, Alumno alumno) {
	        return !request.nombre().equalsIgnoreCase(alumno.getNombre()) ||
	                !request.apellidoPaterno().equalsIgnoreCase(alumno.getApellidoPaterno()) ||
	                !request.apellidoMaterno().equalsIgnoreCase(alumno.getApellidoMaterno());
	    }

	    private String generarMatricula(String nombre, String apellidoPaterno, String apellidoMaterno) {
	        return alumnoRepository.generarMatricula(nombre, apellidoPaterno, apellidoMaterno);
	    }

	    private String generarEmail(String nombre, String apellidoPaterno, String apellidoMaterno) {
	        return alumnoRepository.generarEmail(nombre, apellidoPaterno, apellidoMaterno);
	    }

	    private void regenerarDatosAcademicosAlumno(Alumno alumno, AlumnoRequest request) {
	        String matricula = generarMatricula(
	                request.nombre(),
	                request.apellidoPaterno(),
	                request.apellidoMaterno());

	        String email = generarEmail(
	                request.nombre(),
	                request.apellidoPaterno(),
	                request.apellidoMaterno());

	        alumno.setMatricula(matricula);
	        alumno.setEmail(email);
	    }

}
