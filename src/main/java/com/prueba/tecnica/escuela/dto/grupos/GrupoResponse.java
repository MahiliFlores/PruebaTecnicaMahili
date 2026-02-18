package com.prueba.tecnica.escuela.dto.grupos;

import java.util.List;

import com.prueba.tecnica.escuela.dto.datos.DatosAula;
import com.prueba.tecnica.escuela.dto.datos.DatosCurso;
import com.prueba.tecnica.escuela.dto.datos.DatosMaestro;

public record GrupoResponse(
		 Long id,
	        DatosCurso curso,
	        DatosMaestro maestro,
	        DatosAula aula,
	        List<String> horarios
		
		) {

}
