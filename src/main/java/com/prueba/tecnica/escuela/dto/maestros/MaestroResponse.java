package com.prueba.tecnica.escuela.dto.maestros;

import java.util.List;

import com.prueba.tecnica.escuela.dto.datos.DatosCurso;

public record MaestroResponse(
		    Long id,
	        String nombre,
	        String email,
	        String telefono,
	        List<DatosCurso> cursos
		
		) {

}
