package com.prueba.tecnica.escuela.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prueba.tecnica.escuela.dto.aulas.AulaRequest;
import com.prueba.tecnica.escuela.dto.aulas.AulaResponse;
import com.prueba.tecnica.escuela.services.aulas.AulaService;

@RestController
@RequestMapping("/api/aulas")

public class AulaController extends CommonController<AulaRequest, AulaResponse, AulaService> {
	
	public AulaController(AulaService service) {
        super(service);
    }

}
