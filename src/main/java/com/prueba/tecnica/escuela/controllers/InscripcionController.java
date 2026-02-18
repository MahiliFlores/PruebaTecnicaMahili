package com.prueba.tecnica.escuela.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prueba.tecnica.escuela.dto.inscripciones.InscripcionRequest;
import com.prueba.tecnica.escuela.dto.inscripciones.InscripcionResponse;
import com.prueba.tecnica.escuela.services.inscripciones.InscripcionService;

@RestController
@RequestMapping("/api/inscripciones")
public class InscripcionController extends CommonController<InscripcionRequest, InscripcionResponse, InscripcionService>  {
	
	 public InscripcionController(InscripcionService service) {
	        super(service);
	    }

}
