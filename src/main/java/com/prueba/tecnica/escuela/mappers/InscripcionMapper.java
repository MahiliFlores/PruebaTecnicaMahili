package com.prueba.tecnica.escuela.mappers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Component;

import com.prueba.tecnica.escuela.dto.datos.DatosInscripcion;
import com.prueba.tecnica.escuela.dto.inscripciones.InscripcionRequest;
import com.prueba.tecnica.escuela.dto.inscripciones.InscripcionResponse;
import com.prueba.tecnica.escuela.entities.Alumno;
import com.prueba.tecnica.escuela.entities.Grupo;
import com.prueba.tecnica.escuela.entities.Inscripcion;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class InscripcionMapper implements CommonMapper<InscripcionRequest, InscripcionResponse, Inscripcion> {
	
	
	  private final AlumnoMapper alumnoMapper;

	    private final GrupoMapper grupoMapper;

	    private final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	@Override
	public InscripcionResponse entityToResponse(Inscripcion entity) {
		 if(entity == null) return null;

	        return new InscripcionResponse(
	                entity.getId(),
	                alumnoMapper.alumnoToDatosAlumno(entity.getAlumno()),
	                grupoMapper.grupoToDatosGrupo(entity.getGrupo()),
	                entity.getCalificacion() != null ?
	                        entity.getCalificacion().getCalificacion()
	                        : null,
	                entity.getFechaInscripcion().format(formato));
	}

	@Override
	public Inscripcion requestToEntity(InscripcionRequest request) {
		 if(request == null) return null;
	        return Inscripcion.builder().build();
	}
	
	public Inscripcion requestToEntity(InscripcionRequest request, Alumno alumno, Grupo grupo) {
        if(request == null) return null;
        Inscripcion inscripcion = requestToEntity(request);
        inscripcion.setAlumno(alumno);
        inscripcion.setGrupo(grupo);
        inscripcion.setFechaInscripcion(LocalDate.now());
        return inscripcion;
    }

    public DatosInscripcion inscripcionToDatosInscripcion(Inscripcion inscripcion) {
        if (inscripcion == null) return null;

        return new DatosInscripcion(
                alumnoMapper.alumnoToDatosAlumno(inscripcion.getAlumno()),
                grupoMapper.grupoToDatosGrupo(inscripcion.getGrupo()),
                inscripcion.getFechaInscripcion().format(formato));
    }

}
