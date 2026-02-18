package com.prueba.tecnica.escuela.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prueba.tecnica.escuela.entities.Horario;
import com.prueba.tecnica.escuela.enums.DiasSemana;

@Repository
public interface HorarioRespository extends JpaRepository<Horario, Long>{
	
	boolean existsByGrupoId(Long grupoId);

    List<Horario> findByGrupoIdAndDia(Long grupoId, DiasSemana dia);

    List<Horario> findByGrupoAulaIdAndDia(Long aulaId, DiasSemana dia);

}
