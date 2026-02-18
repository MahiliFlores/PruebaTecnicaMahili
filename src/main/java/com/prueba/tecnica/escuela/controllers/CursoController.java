package com.prueba.tecnica.escuela.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prueba.tecnica.escuela.dto.cursos.CursoRequest;
import com.prueba.tecnica.escuela.dto.cursos.CursoResponse;
import com.prueba.tecnica.escuela.services.cursos.CursoService;

@RestController
@RequestMapping("/api/cursos")

public class CursoController extends CommonController<CursoRequest, CursoResponse, CursoService>  {

	 public CursoController(CursoService service) {
	        super(service);
	    }
}
