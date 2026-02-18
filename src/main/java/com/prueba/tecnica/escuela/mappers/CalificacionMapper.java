package com.prueba.tecnica.escuela.mappers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Component;

import com.prueba.tecnica.escuela.dto.calificaciones.CalificacionRequest;
import com.prueba.tecnica.escuela.dto.calificaciones.CalificacionResponse;
import com.prueba.tecnica.escuela.entities.Calificacion;
import com.prueba.tecnica.escuela.entities.Inscripcion;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class CalificacionMapper implements CommonMapper<CalificacionRequest, CalificacionResponse, Calificacion> {
	
	
	
	 private final InscripcionMapper inscripcionMapper;
	private final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy"); 
	

	@Override
	public CalificacionResponse entityToResponse(Calificacion entity) {
		 if(entity == null) return null;

	        return new CalificacionResponse(
	                entity.getId(),
	                inscripcionMapper.inscripcionToDatosInscripcion(entity.getInscripcion()),
	                entity.getCalificacion(),
	                entity.getFechaRegistro().format(formato));
	}

	@Override
	public Calificacion requestToEntity(CalificacionRequest request) {
		 if(request == null) return null;

	        return  Calificacion.builder()
	                .calificacion(request.calificacion()).build();
	}
	
	
	public Calificacion requestToEntity(CalificacionRequest request, Inscripcion inscripcion) {
        if(request == null) return null;

        Calificacion calificacion = requestToEntity(request);
        calificacion.setInscripcion(inscripcion);
        calificacion.setFechaRegistro(LocalDate.now());
        return calificacion;
    }

}
