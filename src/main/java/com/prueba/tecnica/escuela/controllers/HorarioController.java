package com.prueba.tecnica.escuela.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prueba.tecnica.escuela.dto.horarios.HorarioRequest;
import com.prueba.tecnica.escuela.dto.horarios.HorarioResponse;
import com.prueba.tecnica.escuela.services.horarios.HorarioService;

@RestController
@RequestMapping("/api/horarios")

public class HorarioController extends CommonController<HorarioRequest, HorarioResponse, HorarioService> {
	 public HorarioController(HorarioService service) {
	        super(service);
	    }

}
