package com.prueba.tecnica.escuela.dto.alumnos;

import java.math.BigDecimal;
import java.util.List;

import com.prueba.tecnica.escuela.dto.datos.DatosCalificacion;

public record AlumnoResponse(
		
		  Long id,
	        String nombre,
	        String email,
	        String matricula,
	        String fechaIngreso,
	        List<DatosCalificacion> calificaciones,
	        BigDecimal promedio
	        ) {

}
