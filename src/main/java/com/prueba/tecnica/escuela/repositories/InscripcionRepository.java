package com.prueba.tecnica.escuela.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prueba.tecnica.escuela.entities.Inscripcion;

@Repository
public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {


    boolean existsByAlumnoId(Long maestroId);

    boolean existsByGrupoId(Long grupoId);

    boolean existsByAlumnoIdAndGrupoId(Long alumnoId, Long grupoId);
	
}
