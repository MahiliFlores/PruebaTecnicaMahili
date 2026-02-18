package com.prueba.tecnica.escuela.services.aulas;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.prueba.tecnica.escuela.dto.aulas.AulaRequest;
import com.prueba.tecnica.escuela.dto.aulas.AulaResponse;
import com.prueba.tecnica.escuela.entities.Aula;
import com.prueba.tecnica.escuela.exceptions.EntidadRelacionadaException;
import com.prueba.tecnica.escuela.mappers.AulaMapper;
import com.prueba.tecnica.escuela.repositories.AulaRepository;
import com.prueba.tecnica.escuela.repositories.GrupoRepository;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@AllArgsConstructor
@Transactional
@Slf4j
public class AulaServiceImpl implements AulaService {
	
	
	 private final AulaRepository aulaRepository;
	    private final GrupoRepository grupoRepository;
	    private final AulaMapper aulaMapper;

	@Override
    @Transactional(readOnly = true)
	public List<AulaResponse> listar() {
		 log.info("Listado de todas las aulas solicitado");
	        return aulaRepository.findAll().stream()
	                .map(aulaMapper::entityToResponse).toList();
	}

	@Override
    @Transactional(readOnly = true)
	public AulaResponse obtenerPorId(Long id) {
		 return aulaMapper.entityToResponse(getAulaOrThrow(id));
	}

	@Override
	public AulaResponse registrar(AulaRequest request) {
		 log.info("Registrando nueva Aula: {}", request.nombre());

	        validarNombreUnico(request.nombre());
	        Aula aula = aulaRepository.save(aulaMapper.requestToEntity(request));
	        log.info("Nueva Aula registrada: {}", aula.getNombre());
	        return aulaMapper.entityToResponse(aula);
	}

	@Override
	public AulaResponse actualizar(AulaRequest request, Long id) {
		 Aula aula = getAulaOrThrow(id);
	        log.info("Actualizando Aula: {}", aula.getNombre());
	        validarCambiosUnicos(aula, request);
	        aula.setCapacidad(request.capacidad());
	        log.info("Aula actualizada {}", aula.getNombre());
	        return aulaMapper.entityToResponse(aula);
	}

	@Override
	public void eliminar(Long id) {
		Aula aula = getAulaOrThrow(id);
        log.info("Eliminando aula {}", aula);

        if (grupoRepository.existsByAulaId(id)) {
            throw new EntidadRelacionadaException(
                    "No se puede eliminar el Aula ya que tiene grupos asignados");
        }
        aulaRepository.delete(aula);
        log.info("Aula eliminada con id: {}", id);
    } 
	
	
	//MÉTODOS AUXILIARES
	 private Aula getAulaOrThrow(Long id) {
	        log.info("Buscando Aula con el id: {}", id);
	        return aulaRepository.findById(id).orElseThrow(() ->
	                new NoSuchElementException("Aula no encontrada con el id: " + id));
	}
	 
	 

	    private void validarNombreUnico(String nombre) {
	        if (aulaRepository.existsByNombreIgnoreCase(nombre)) {
	            throw new IllegalArgumentException(
	                    "Ya existe un Aula registrada con el nombre: " + nombre);
	        }
	        
	    }
	        
	        private void validarCambiosUnicos(Aula aula, AulaRequest request) {
	            if (!aula.getNombre().equalsIgnoreCase(request.nombre())) {
	                validarNombreUnico(request.nombre());
	            }
	        }
}


