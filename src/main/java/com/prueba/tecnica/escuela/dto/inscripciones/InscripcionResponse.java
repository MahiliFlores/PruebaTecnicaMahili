package com.prueba.tecnica.escuela.dto.inscripciones;

import java.math.BigDecimal;

import com.prueba.tecnica.escuela.dto.datos.DatosAlumno;
import com.prueba.tecnica.escuela.dto.datos.DatosGrupo;

public record InscripcionResponse(
		
		    Long id,
	        DatosAlumno alumno,
	        DatosGrupo grupo,
	        BigDecimal calificacion,
	        String fechaInscripcion
		
		
		) {

}
