package com.prueba.tecnica.escuela.mappers;

import java.util.List;

import org.springframework.stereotype.Component;

import com.prueba.tecnica.escuela.dto.datos.DatosCurso;
import com.prueba.tecnica.escuela.dto.datos.DatosMaestro;
import com.prueba.tecnica.escuela.dto.maestros.MaestroRequest;
import com.prueba.tecnica.escuela.dto.maestros.MaestroResponse;
import com.prueba.tecnica.escuela.entities.Maestro;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class MaestroMapper implements CommonMapper<MaestroRequest, MaestroResponse, Maestro> {
	
	
	 private final CursoMapper cursoMapper;
	

	@Override
	public MaestroResponse entityToResponse(Maestro entity) {
		if(entity == null) return null;

        List<DatosCurso> cursos = maestroToDatosCurso(entity);

        return new MaestroResponse(
                entity.getId(),
                String.join(" ",
                        entity.getNombre(),
                        entity.getApellidoPaterno(),
                        entity.getApellidoMaterno()),
                entity.getEmail(),
                entity.getTelefono(),
                cursos
        );
	}

	@Override
	public Maestro requestToEntity(MaestroRequest request) {
		if(request == null) return null;

        return Maestro.builder()
                .nombre(request.nombre())
                .apellidoPaterno(request.apellidoPaterno())
                .apellidoMaterno(request.apellidoMaterno())
                .email(request.email())
                .telefono(request.telefono())
                .build();
	}
	
	
	

   
	private List<DatosCurso> maestroToDatosCurso(Maestro maestro) {
	    // Si el maestro o su lista de grupos es nula, regresamos lista vacía sin llamar a .stream()
	    if (maestro == null || maestro.getGrupos() == null) {
	        return java.util.Collections.emptyList();
	    }

	    return maestro.getGrupos().stream()
	            .map(grupo -> cursoMapper.cursoToDatosCurso(grupo.getCurso()))
	            .toList();
	}
	
    

    public DatosMaestro maestroToDatosMaestro(Maestro maestro) {
        if (maestro == null) return null;

        return new DatosMaestro(
                String.join(" ",
                        maestro.getNombre(),
                        maestro.getApellidoPaterno(),
                        maestro.getApellidoMaterno()),
                maestro.getEmail(),
                maestro.getTelefono());
    }
}
	
	

