package com.prueba.tecnica.escuela.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prueba.tecnica.escuela.dto.maestros.MaestroRequest;
import com.prueba.tecnica.escuela.dto.maestros.MaestroResponse;
import com.prueba.tecnica.escuela.services.maestros.MaestroService;

@RestController
@RequestMapping("/api/maestros")


public class MaestroController extends CommonController<MaestroRequest, MaestroResponse, MaestroService>  {
	
	public MaestroController(MaestroService service) {
        super(service);
    }

}
