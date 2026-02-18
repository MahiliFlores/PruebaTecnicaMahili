package com.prueba.tecnica.escuela.enums;

import java.util.NoSuchElementException;

import lombok.AllArgsConstructor;
import lombok.Getter;


@AllArgsConstructor
@Getter
public enum DiasSemana {

	LUNES("Lunes"),
    MARTES("Martes"),
    MIERCOLES("Miércoles"),
    JUEVES("Jueves"),
    VIERNES("Viernes"),
    SABADO("Sábado");

    private final String descripcion;

    private static String quitarAcentos(String s) {
        return s.toLowerCase()
                .replace("á","a").replace("é","e")
                .replace("í","i").replace("ó","o")
                .replace("ú","u").replace("ü","u");
    }

    public static DiasSemana fromDescripcion(String descripcion) {
        String buscado = quitarAcentos(descripcion.trim());
        for (DiasSemana dia : values()) {
            String descDia = quitarAcentos(dia.descripcion);
            if (descDia.equals(buscado))
                return dia;
        }
        throw new NoSuchElementException("No existe Día de la semana con la descripción: " + descripcion);
    }
	
}
