package com.prueba.tecnica.escuela.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prueba.tecnica.escuela.dto.calificaciones.CalificacionRequest;
import com.prueba.tecnica.escuela.dto.calificaciones.CalificacionResponse;
import com.prueba.tecnica.escuela.services.calificaciones.CalificacionService;

@RestController
@RequestMapping("/api/calificaciones")

public class CalificacionController extends CommonController<CalificacionRequest, CalificacionResponse, CalificacionService> {
	
	public CalificacionController(CalificacionService service) {
        super(service);
    }

}
