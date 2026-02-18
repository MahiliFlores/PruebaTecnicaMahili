package com.prueba.tecnica.escuela.mappers;

import org.springframework.stereotype.Component;

import com.prueba.tecnica.escuela.dto.aulas.AulaRequest;
import com.prueba.tecnica.escuela.dto.aulas.AulaResponse;
import com.prueba.tecnica.escuela.dto.datos.DatosAula;
import com.prueba.tecnica.escuela.entities.Aula;

@Component

public class AulaMapper implements CommonMapper<AulaRequest, AulaResponse, Aula> {

	@Override
	public AulaResponse entityToResponse(Aula entity) {
		 if(entity == null) return null;

	        return new AulaResponse(
	                entity.getId(),
	                entity.getNombre(),
	                entity.getCapacidad());
	}

	@Override
	public Aula requestToEntity(AulaRequest request) {
		  if(request == null) return null;

	        return Aula.builder()
	                .nombre(request.nombre())
	                .capacidad(request.capacidad())
	                .build();
	    }

	    public DatosAula aulaToDatosAula(Aula aula) {
	        if (aula == null) return null;

	        return new DatosAula(aula.getNombre(), aula.getCapacidad());
	    }
}
