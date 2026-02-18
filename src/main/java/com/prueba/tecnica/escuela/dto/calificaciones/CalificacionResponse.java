package com.prueba.tecnica.escuela.dto.calificaciones;

import java.math.BigDecimal;

import com.prueba.tecnica.escuela.dto.datos.DatosInscripcion;

public record CalificacionResponse(
		    Long id,
	        DatosInscripcion inscripcion,
	        BigDecimal calificacion,
	        String fechaRegistro
		
		
		
		) {

}
