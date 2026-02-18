package com.prueba.tecnica.escuela.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prueba.tecnica.escuela.dto.alumnos.AlumnoRequest;
import com.prueba.tecnica.escuela.dto.alumnos.AlumnoResponse;
import com.prueba.tecnica.escuela.services.alumnos.AlumnoService;

@RestController
@RequestMapping("/api/alumnos")
public class AlumnoController extends CommonController<AlumnoRequest, AlumnoResponse, AlumnoService> {
	
	public AlumnoController(AlumnoService service) {
        super(service);
    }

}
