package com.prueba.tecnica.escuela.services.cursos;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.prueba.tecnica.escuela.dto.cursos.CursoRequest;
import com.prueba.tecnica.escuela.dto.cursos.CursoResponse;
import com.prueba.tecnica.escuela.entities.Curso;
import com.prueba.tecnica.escuela.exceptions.EntidadRelacionadaException;
import com.prueba.tecnica.escuela.mappers.CursoMapper;
import com.prueba.tecnica.escuela.repositories.CursoRepository;
import com.prueba.tecnica.escuela.repositories.GrupoRepository;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@AllArgsConstructor
@Transactional
@Slf4j
public class CursoServiceImpl implements CursoService{
	
	
	private final CursoRepository cursoRepository;
    private final GrupoRepository grupoRepository;
    private final CursoMapper cursoMapper;
    
    

	@Override
	@Transactional(readOnly = true)
	public List<CursoResponse> listar() {
		log.info("Listado de todos los Cursos solicitado");
        return cursoRepository.findAll().stream()
                .map(cursoMapper::entityToResponse).toList();
	}

	@Override
	@Transactional(readOnly = true)
	public CursoResponse obtenerPorId(Long id) {
		 return cursoMapper.entityToResponse(getCursoOrThrow(id));
	}

	@Override
	public CursoResponse registrar(CursoRequest request) {
		log.info("Registrando nuevo Curso: {}", request.nombre());
        validarNombreUnico(request.nombre());
        Curso curso = cursoRepository.save(cursoMapper.requestToEntity(request));
        log.info("Nuevo Curso registrado: {}", curso.getNombre());
        return cursoMapper.entityToResponse(curso);
	}

	@Override
	public CursoResponse actualizar(CursoRequest request, Long id) {
		  Curso curso = getCursoOrThrow(id);
	        log.info("Actualizando Curso: {}", curso.getNombre());
	        validarCambiosUnicos(curso, request);
	        curso.setDescripcion(request.descripcion());
	        curso.setCreditos(request.creditos());

	        log.info("Curso actualizado {}", curso.getNombre());
	        return cursoMapper.entityToResponse(curso);
	}
	
	
	
	@Override
	public void eliminar(Long id) {
		 Curso curso = getCursoOrThrow(id);
	        log.info("Eliminando Curso {}", curso.getId());

	        if (grupoRepository.existsByCursoId(id)) {
	            throw new EntidadRelacionadaException(
	                    "No se puede eliminar el Curso ya que tiene grupos asignados");
	        }

	        cursoRepository.delete(curso);
	        log.info("Curso con id {} eliminado", id);
	}
	
	
	//MPETODOS AUXLIARES
	 private Curso getCursoOrThrow(Long id) {
	        log.info("Buscando Curso con el id: {}", id);
	        return cursoRepository.findById(id).orElseThrow(() ->
	                new NoSuchElementException("Curso no encontrado con el id: " + id));
	    }

	    private void validarNombreUnico(String nombre) {
	        if (cursoRepository.existsByNombreIgnoreCase(nombre)) {
	            throw new IllegalArgumentException(
	                    "Ya existe un curso registrado con el nombre: " + nombre);
	        }
	    }

	    private void validarCambiosUnicos(Curso curso, CursoRequest request) {
	        if (!curso.getNombre().equalsIgnoreCase(request.nombre())) {
	            validarNombreUnico(request.nombre());
	        }
	    }

}
