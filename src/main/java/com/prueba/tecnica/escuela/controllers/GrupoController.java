package com.prueba.tecnica.escuela.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prueba.tecnica.escuela.dto.grupos.GrupoRequest;
import com.prueba.tecnica.escuela.dto.grupos.GrupoResponse;
import com.prueba.tecnica.escuela.services.grupos.GrupoService;

@RestController
@RequestMapping("/api/grupos")

public class GrupoController extends CommonController<GrupoRequest, GrupoResponse, GrupoService>{
	 public GrupoController(GrupoService service) {
	        super(service);
	    }

}
