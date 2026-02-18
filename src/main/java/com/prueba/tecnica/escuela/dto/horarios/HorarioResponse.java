package com.prueba.tecnica.escuela.dto.horarios;

import com.prueba.tecnica.escuela.dto.datos.DatosGrupo;

public record HorarioResponse(
		Long id,
		DatosGrupo grupo,
		String horario
		
		
		) {

}
