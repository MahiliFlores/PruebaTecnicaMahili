package com.prueba.tecnica.escuela.dto.aulas;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record AulaRequest(
		
		@NotBlank(message = "El nombre es requerido")
        @Size(min = 5, max = 30, message = "El nombre debe tener entre 5 y 30 caracteres")
        String nombre,

        @NotNull(message = "La capacidad es requerida")
        @Min(value = 10, message = "La capacidad mínima son 10")
        @Max(value = 50, message = "La capacidad máxima son 50")
        Integer capacidad
        ) {

}
