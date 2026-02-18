package com.prueba.tecnica.escuela.mappers;

import org.springframework.stereotype.Component;

import com.prueba.tecnica.escuela.dto.cursos.CursoRequest;
import com.prueba.tecnica.escuela.dto.cursos.CursoResponse;
import com.prueba.tecnica.escuela.dto.datos.DatosCurso;
import com.prueba.tecnica.escuela.entities.Curso;

@Component
public class CursoMapper implements CommonMapper<CursoRequest, CursoResponse, Curso>{

	@Override
	public CursoResponse entityToResponse(Curso entity) {
		 if(entity == null) return null;

	        String descripcion = entity.getDescripcion() == null ? "Sin descripción" : entity.getDescripcion();
	        return new CursoResponse(
	                entity.getId(),
	                entity.getNombre(),
	                descripcion,
	                entity.getCreditos());
	}

	@Override
	public Curso requestToEntity(CursoRequest request) {
		  if(request == null) return null;

	        return Curso.builder()
	                .nombre(request.nombre())
	                .descripcion(request.descripcion())
	                .creditos(request.creditos())
	                .build();
	}
	
	
	 public DatosCurso cursoToDatosCurso(Curso curso) {
	        if (curso == null) return null;

	        String descripcion = curso.getDescripcion() == null ?
	                "Sin descripción" : curso.getDescripcion();

	        return new DatosCurso(
	                curso.getNombre(),
	                descripcion,
	                curso.getCreditos());
	    }

}
