package com.prueba.tecnica.escuela.dto.calificaciones;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CalificacionRequest(
		    @NotNull(message = "El id de la inscripción es requerido")
	        @Positive(message = "El id de la inscripción debe ser positivo")
	        Long idInscripcion,

	        @DecimalMin(value = "0.0", message = "El valor mínimo de la calificación es 0.0")
	        @DecimalMax(value = "10.0", message = "El valor máximo de la calificación es 10.0")
	        BigDecimal calificacion
	        ) {

}
