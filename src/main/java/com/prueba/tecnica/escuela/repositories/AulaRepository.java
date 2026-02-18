package com.prueba.tecnica.escuela.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prueba.tecnica.escuela.entities.Aula;

@Repository
public interface AulaRepository extends JpaRepository<Aula, Long>{

	boolean existsByNombreIgnoreCase(String nombre);
	
}
