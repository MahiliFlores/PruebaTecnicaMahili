package com.prueba.tecnica.escuela.mappers;

import org.springframework.stereotype.Component;

import com.prueba.tecnica.escuela.dto.horarios.HorarioRequest;
import com.prueba.tecnica.escuela.dto.horarios.HorarioResponse;
import com.prueba.tecnica.escuela.entities.Grupo;
import com.prueba.tecnica.escuela.entities.Horario;
import com.prueba.tecnica.escuela.enums.DiasSemana;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor

public class HorarioMapper implements CommonMapper<HorarioRequest, HorarioResponse, Horario>{
	
	
	 private final GrupoMapper grupoMapper;


	@Override
	public HorarioResponse entityToResponse(Horario entity) {
		if(entity == null) return null;
        return new HorarioResponse(
                entity.getId(),
                grupoMapper.grupoToDatosGrupo(entity.getGrupo()),
                String.join(" ",
                        entity.getDia().getDescripcion(),
                        entity.getHoraInicio(),
                        entity.getHoraFin())
        );
	}

	@Override
	public Horario requestToEntity(HorarioRequest request) {
		 if(request == null) return null;
	        Horario horario = new Horario();
	        horario.setHoraInicio(request.horaInicio());
	        horario.setHoraFin(request.horaFin());
	        return horario;
	}
	
	 public Horario requestToEntity(HorarioRequest request, DiasSemana dia, Grupo grupo) {
	        if(request == null) return null;
	        Horario horario = requestToEntity(request);
	        horario.setDia(dia);
	        horario.setGrupo(grupo);
	        return horario;
	    }

}
