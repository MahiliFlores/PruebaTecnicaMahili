package com.prueba.tecnica.escuela.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.prueba.tecnica.escuela.entities.Grupo;

public interface GrupoRepository extends JpaRepository<Grupo, Long>{

	 boolean existsByMaestroId(Long maestroId);

	    boolean existsByAulaId(Long aulaId);

	    boolean existsByCursoId(Long cursoId);

	    boolean existsByCursoIdAndMaestroIdAndAulaIdAndPeriodo(Long cursoId, Long maestroId, Long aulaId, String periodo);
	
}
