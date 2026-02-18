package com.prueba.tecnica.escuela.services.grupos;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.prueba.tecnica.escuela.dto.grupos.GrupoRequest;
import com.prueba.tecnica.escuela.dto.grupos.GrupoResponse;
import com.prueba.tecnica.escuela.entities.Aula;
import com.prueba.tecnica.escuela.entities.Curso;
import com.prueba.tecnica.escuela.entities.Grupo;
import com.prueba.tecnica.escuela.entities.Maestro;
import com.prueba.tecnica.escuela.exceptions.EntidadRelacionadaException;
import com.prueba.tecnica.escuela.mappers.GrupoMapper;
import com.prueba.tecnica.escuela.repositories.AulaRepository;
import com.prueba.tecnica.escuela.repositories.CursoRepository;
import com.prueba.tecnica.escuela.repositories.GrupoRepository;
import com.prueba.tecnica.escuela.repositories.HorarioRespository;
import com.prueba.tecnica.escuela.repositories.InscripcionRepository;
import com.prueba.tecnica.escuela.repositories.MaestroRepository;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@AllArgsConstructor
@Transactional
@Slf4j
public class GrupoServiceImpl implements GrupoService{
	
	

    private final GrupoRepository grupoRepository;
    private final CursoRepository cursoRepository;
    private final MaestroRepository maestroRepository;
    private final AulaRepository aulaRepository;
    private final InscripcionRepository inscripcionRepository;
    private final HorarioRespository horarioRespository;
    private final GrupoMapper grupoMapper;
    
    
    
    
	@Override
	@Transactional(readOnly = true)
	public List<GrupoResponse> listar() {
		  log.info("Listado de todos los Grupos solicitado");
	        return grupoRepository.findAll().stream()
	                .map(grupoMapper::entityToResponse).toList();
	}
	
	
	@Override
    @Transactional(readOnly = true)
	public GrupoResponse obtenerPorId(Long id) {
		return grupoMapper.entityToResponse(getGrupoOrThrow(id));
    
	}
	
	
	
	@Override
	public GrupoResponse registrar(GrupoRequest request) {
		 log.info("Registrando nuevo Grupo");

	        Curso curso = getCursoOrThrow(request.idCurso());
	        Maestro maestro = getMaestroOrThrow(request.idMaestro());
	        Aula aula = getAulaOrThrow(request.idAula());

	        validarUnicos(curso.getId(), maestro.getId(), aula.getId(), request.periodo());

	        Grupo grupo = grupoRepository.save(grupoMapper.requestToEntity(request, curso, maestro, aula));

	        log.info("Nuevo Grupo registrado para el curso de {} con el maestro {} en el aula {} para el periodo {}",
	                grupo.getCurso().getNombre(), grupo.getMaestro().getNombre(), grupo.getAula().getNombre(), grupo.getPeriodo());
	        return grupoMapper.entityToResponse(grupo);
	}
	
	
	@Override
	public GrupoResponse actualizar(GrupoRequest request, Long id) {
		Grupo grupo = getGrupoOrThrow(id);
        log.info("Actualizando Grupo: {}", grupo);

        Curso curso = getCursoOrThrow(request.idCurso());
        Maestro maestro = getMaestroOrThrow(request.idMaestro());
        Aula aula = getAulaOrThrow(request.idAula());

        if (cambioEnDatosGrupo(grupo, curso, maestro, aula, request.periodo())) {
            validarUnicos(curso.getId(), maestro.getId(), aula.getId(), request.periodo());
        }
        grupo.setCurso(curso);
        grupo.setMaestro(maestro);
        grupo.setAula(aula);
        grupo.setPeriodo(request.periodo());

        log.info("Grupo actualizado con id {} para el curso de {} con el maestro {} en el aula {} para el periodo {}",
                grupo.getId(), grupo.getCurso().getNombre(), grupo.getMaestro().getNombre(),
                grupo.getAula().getNombre(), grupo.getPeriodo());
        return grupoMapper.entityToResponse(grupo);
	}
	
	
	
	@Override
	public void eliminar(Long id) {
		   Grupo grupo = getGrupoOrThrow(id);
	        log.info("Eliminando Grupo con id: {}", id);

	        validarRelacionesAlEliminar(id);

	        grupoRepository.delete(grupo);
	        log.info("Grupo eliminado con id: {}", id);
		
	}
	
	
	//MPETODOS AUXILIARES
	
	  private Grupo getGrupoOrThrow(Long id) {
	        log.info("Buscando Grupo con el id: {}", id);
	        return grupoRepository.findById(id).orElseThrow(() ->
	                new NoSuchElementException("Grupo no encontrado con el id: " + id));
	    }

	    private Curso getCursoOrThrow(Long id) {
	        log.info("Buscando Curso con id: {}", id);
	        return cursoRepository.findById(id).orElseThrow(() ->
	                new NoSuchElementException("Curso no encontrado con el id: " + id));
	    }

	    private Maestro getMaestroOrThrow(Long id) {
	        log.info("Buscando Maestro con id: {}", id);
	        return maestroRepository.findById(id).orElseThrow(() ->
	                new NoSuchElementException("Maestro no encontrado con el id: " + id));
	    }

	    private Aula getAulaOrThrow(Long id) {
	        log.info("Buscando Aula con id: {}", id);
	        return aulaRepository.findById(id).orElseThrow(() ->
	                new NoSuchElementException("Aula no encontrado con el id: " + id));
	    }

	    private void validarUnicos(Long cursoId, Long maestroId, Long aulaId, String periodo) {
	        if (grupoRepository.existsByCursoIdAndMaestroIdAndAulaIdAndPeriodo(
	                cursoId, maestroId, aulaId, periodo)) {
	            throw new IllegalArgumentException(
	                    "Ya existe un Grupo con esta combinación de curso, maestro, aula y periodo");
	        }
	    }

	    private boolean cambioEnDatosGrupo(Grupo grupo, Curso curso, Maestro maestro, Aula aula, String periodo) {
	        return !grupo.getCurso().equals(curso) ||
	                !grupo.getMaestro().equals(maestro) ||
	                !grupo.getAula().equals(aula) ||
	                !grupo.getPeriodo().equalsIgnoreCase(periodo);
	    }

	    private void validarRelacionesAlEliminar(Long id) {
	        if (inscripcionRepository.existsByGrupoId(id)) {
	            throw new EntidadRelacionadaException("No se puede eliminar el Grupo ya que tiene Inscripciones asignadas");
	        }

	        if (horarioRespository.existsByGrupoId(id)) {
	            throw new EntidadRelacionadaException("No se puede eliminar el Grupo ya que tiene Horarios asignados");
	        }
	    }

}
