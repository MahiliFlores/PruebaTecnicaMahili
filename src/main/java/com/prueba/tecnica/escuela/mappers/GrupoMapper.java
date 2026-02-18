package com.prueba.tecnica.escuela.mappers;

import org.springframework.stereotype.Component;

import com.prueba.tecnica.escuela.dto.datos.DatosGrupo;
import com.prueba.tecnica.escuela.dto.grupos.GrupoRequest;
import com.prueba.tecnica.escuela.dto.grupos.GrupoResponse;
import com.prueba.tecnica.escuela.entities.Aula;
import com.prueba.tecnica.escuela.entities.Curso;
import com.prueba.tecnica.escuela.entities.Grupo;
import com.prueba.tecnica.escuela.entities.Maestro;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class GrupoMapper implements CommonMapper<GrupoRequest, GrupoResponse, Grupo> {
	
	
	
	    private final MaestroMapper maestroMapper;
	    private final AulaMapper aulaMapper;
	    private final CursoMapper cursoMapper;
	    

	@Override
	public GrupoResponse entityToResponse(Grupo entity) {
		if(entity == null) return null;

       
		// Manejar la lista de horarios de forma segura para evitar el NullPointerException
	    java.util.List<String> horariosFormateados = (entity.getHorarios() == null) 
	            ? java.util.Collections.emptyList() 
	            : entity.getHorarios().stream()
	                .map(horario -> String.join(" ",
	                        horario.getDia().getDescripcion(),
	                        String.join(" - ",
	                                horario.getHoraInicio(),
	                                horario.getHoraFin())))
	                .toList();

	    // Retornamos la respuesta ocupando la lista segura
	    return new GrupoResponse(
	            entity.getId(),
	            cursoMapper.cursoToDatosCurso(entity.getCurso()),
	            maestroMapper.maestroToDatosMaestro(entity.getMaestro()),
	            aulaMapper.aulaToDatosAula(entity.getAula()),
	            horariosFormateados
	    );
	}

	@Override
	public Grupo requestToEntity(GrupoRequest request) {
		if(request == null) return null;

        return Grupo.builder()
                .periodo(request.periodo())
                .build();
	}
	
	   public Grupo requestToEntity(GrupoRequest request, Curso curso, Maestro maestro, Aula aula) {
	        if(request == null) return null;

	        Grupo grupo = requestToEntity(request);
	        grupo.setCurso(curso);
	        grupo.setMaestro(maestro);
	        grupo.setAula(aula);
	        return grupo;
	    }

	    public DatosGrupo grupoToDatosGrupo(Grupo entity) {
	        if (entity == null) return null;

	        return new DatosGrupo(
	                entity.getCurso().getNombre(),
	                String.join(" ",
	                        entity.getMaestro().getNombre(),
	                        entity.getMaestro().getApellidoPaterno(),
	                        entity.getMaestro().getApellidoMaterno()),
	                entity.getAula().getNombre(),
	                entity.getPeriodo()
	        );
	    }

}
