package com.prueba.tecnica.escuela.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prueba.tecnica.escuela.entities.Maestro;

@Repository
public interface MaestroRepository extends JpaRepository<Maestro, Long>{
	
	   boolean existsByEmailIgnoreCase(String email);

	    boolean existsByTelefono(String telefono);

	    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);

	    boolean existsByTelefonoAndIdNot(String telefono, Long id);

}
