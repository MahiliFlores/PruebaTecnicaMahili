package com.prueba.tecnica.escuela.services.calificaciones;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.prueba.tecnica.escuela.dto.calificaciones.CalificacionRequest;
import com.prueba.tecnica.escuela.dto.calificaciones.CalificacionResponse;
import com.prueba.tecnica.escuela.entities.Calificacion;
import com.prueba.tecnica.escuela.entities.Inscripcion;
import com.prueba.tecnica.escuela.mappers.CalificacionMapper;
import com.prueba.tecnica.escuela.repositories.CalificacionRepository;
import com.prueba.tecnica.escuela.repositories.InscripcionRepository;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@AllArgsConstructor
@Transactional
@Slf4j

public class CalificacionServiceImpl implements CalificacionService{
	
	private final CalificacionRepository calificacionRepository;
    private final InscripcionRepository inscripcionRepository;
    private final CalificacionMapper calificacionMapper;
    

	@Override
	@Transactional(readOnly = true)
	public List<CalificacionResponse> listar() {
		 log.info("Listado de todas las calificaciones solicitado");
	        return calificacionRepository.findAll().stream()
	                .map(calificacionMapper::entityToResponse).toList();
	}

	@Override
	@Transactional(readOnly = true)
	public CalificacionResponse obtenerPorId(Long id) {
		 return calificacionMapper.entityToResponse(getCalificacionOrThrow(id));
	}

	@Override
	public CalificacionResponse registrar(CalificacionRequest request) {
		 log.info("Registrando nueva calificación para Inscripción id: {}", request.idInscripcion());

	        Inscripcion inscripcion = getInscripcionOrThrow(request.idInscripcion());
	        validarUnicos(request.idInscripcion());

	        Calificacion calificacion = calificacionRepository.save(
	                calificacionMapper.requestToEntity(request, inscripcion));

	        log.info("Nueva calificación registrada: {}", calificacion.getCalificacion());
	        return calificacionMapper.entityToResponse(calificacion);
	}

	@Override
	public CalificacionResponse actualizar(CalificacionRequest request, Long id) {
		 Calificacion calificacion = getCalificacionOrThrow(id);
	        log.info("Actualizando calificación con id: {}", id);

	        Inscripcion inscripcion = getInscripcionOrThrow(request.idInscripcion());

	        if (cambioEnDatosCalificacion(calificacion, inscripcion)) {
	            validarUnicos(inscripcion.getId());
	        }

	        calificacion.setInscripcion(inscripcion);
	        calificacion.setCalificacion(request.calificacion());

	        log.info("Calificación actualizada: {}", calificacion.getCalificacion());
	        return calificacionMapper.entityToResponse(calificacion);
	}
	

	@Override
	public void eliminar(Long id) {
		Calificacion calificacion = getCalificacionOrThrow(id);
        log.info("Eliminando calificación con id: {}", id);

        // Desasociar la calificación de la inscripción
        Inscripcion inscripcion = calificacion.getInscripcion();
        if (inscripcion != null)
            inscripcion.setCalificacion(null);

        calificacionRepository.delete(calificacion);
        log.info("Calificación con id: {} eliminada", id);
		
        
        
        }

	
	
	//MÉTODOS AUXILIARES
	
	   private Calificacion getCalificacionOrThrow(Long id) {
	        log.info("Buscando Calificación con el id: {}", id);
	        return calificacionRepository.findById(id).orElseThrow(() ->
	                new NoSuchElementException("Calificación no encontrada con el id: " + id));
	    }

	    private Inscripcion getInscripcionOrThrow(Long id) {
	        log.info("Buscando inscripción con id: {}", id);
	        return inscripcionRepository.findById(id).orElseThrow(() ->
	                new NoSuchElementException("Inscripción no encontrada con id: " + id));
	    }

	    private void validarUnicos(Long id) {
	        if (calificacionRepository.existsByInscripcionId(id)) {
	            throw new IllegalArgumentException(
	                    "Ya existe una calificación para la inscripción con id: " + id);
	        }
	    }

	    private boolean cambioEnDatosCalificacion(Calificacion calificacion, Inscripcion inscripcion) {
	        return !calificacion.getInscripcion().equals(inscripcion);
	    }
}
