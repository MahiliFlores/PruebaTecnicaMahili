package com.prueba.tecnica.escuela.dto.horarios;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record HorarioRequest(
		    @NotNull(message = "El id del grupo es requerido")
	        @Positive(message = "El id del grupo debe ser positivo")
	        Long idGrupo,

	        @NotBlank(message = "El día es requerido")
	        @Size(max = 15, message = "El día no puede tener más de 15 caracteres")
	        String dia,

	        @NotBlank(message = "La hora de inicio es requerida")
	        @Pattern(regexp = "^[0-9]{2}:[0-9]{2}$", message = "El formato de la hora de inicio es HH:mm")
	        String horaInicio,

	        @NotBlank(message = "La hora de fin es requerida")
	        @Pattern(regexp = "^[0-9]{2}:[0-9]{2}$", message = "El formato de la hora de fin es HH:mm")
	        String horaFin
		
		
		) {

}
