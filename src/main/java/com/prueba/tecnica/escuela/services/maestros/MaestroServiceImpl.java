package com.prueba.tecnica.escuela.services.maestros;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.prueba.tecnica.escuela.dto.maestros.MaestroRequest;
import com.prueba.tecnica.escuela.dto.maestros.MaestroResponse;
import com.prueba.tecnica.escuela.entities.Maestro;
import com.prueba.tecnica.escuela.exceptions.EntidadRelacionadaException;
import com.prueba.tecnica.escuela.mappers.MaestroMapper;
import com.prueba.tecnica.escuela.repositories.GrupoRepository;
import com.prueba.tecnica.escuela.repositories.MaestroRepository;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@AllArgsConstructor
@Transactional
@Slf4j
public class MaestroServiceImpl implements MaestroService {
	
	
    private final MaestroRepository maestroRepository;
    private final GrupoRepository grupoRepository;
    private final MaestroMapper maestroMapper;

    
    
    
	@Override
	@Transactional(readOnly = true)
	public List<MaestroResponse> listar() {
		 log.info("Listado de todos los maestros solicitado");
	        return maestroRepository.findAll().stream()
	                .map(maestroMapper::entityToResponse).toList();
	}

	
	
	@Override
    @Transactional(readOnly = true)
	public MaestroResponse obtenerPorId(Long id) {
		 return maestroMapper.entityToResponse(getMaestroOrThrow(id));
	}
	
	

	@Override
	public MaestroResponse registrar(MaestroRequest request) {
		 log.info("Registrando nuevo Maestro: {}", request.nombre());

	        validarEmailUnico(request.email());
	        validarTelefonoUnico(request.telefono());

	        Maestro maestro = maestroRepository.save(maestroMapper.requestToEntity(request));
	        log.info("Nuevo Maestro registrado: {}", maestro.getNombre());

	        return maestroMapper.entityToResponse(maestro);
	}

	@Override
	public MaestroResponse actualizar(MaestroRequest request, Long id) {
		Maestro maestro = getMaestroOrThrow(id);
        log.info("Actualizando Maestro: {}", id);

        validarCambiosUnicos(request, id);

        maestro.setNombre(request.nombre());
        maestro.setApellidoPaterno(request.apellidoPaterno());
        maestro.setApellidoMaterno(request.apellidoMaterno());
        maestro.setEmail(request.email());
        maestro.setTelefono(request.telefono());

        log.info("Maestro actualizado: {}", id);
        /* No usamos .save() ya que JPA junto a @Transaction hace un
        * guardado automático si detecta cambios en la entidad */
        return maestroMapper.entityToResponse(maestro);
	}

	@Override
	public void eliminar(Long id) {
		 Maestro maestro = getMaestroOrThrow(id);
	        log.info("Eliminando Maestro: {}", id);

	        if (grupoRepository.existsByMaestroId(id)) {
	            throw new EntidadRelacionadaException(
	                    "No se puede eliminar al Maestro ya que tiene grupos asignados");
	        }

	        maestroRepository.delete(maestro);
	        log.info("Maestro con id {} eliminado", id);
	}
	
	
	
	//AUX
	
	 private Maestro getMaestroOrThrow(Long id) {
	        log.info("Buscando Maestro con id: {}", id);
	        return maestroRepository.findById(id).orElseThrow(() ->
	                new NoSuchElementException("Maestro no encontrado con el id: " + id));
	    }

	    private void validarEmailUnico(String email) {
	        if (maestroRepository.existsByEmailIgnoreCase(email)){
	            throw new IllegalArgumentException("Ya existe un Maestro registrado con el email: " + email);
	        }
	    }

	    private void validarTelefonoUnico(String telefono) {
	        if (maestroRepository.existsByTelefono(telefono)){
	            throw new IllegalArgumentException("Ya existe un Maestro registrado con el teléfono: " + telefono);
	        }
	    }

	    private void validarCambiosUnicos(MaestroRequest request, Long id) {
	        if (maestroRepository.existsByEmailIgnoreCaseAndIdNot(request.email(), id)) {
	            throw new IllegalArgumentException(
	                    "Ya existe un Maestro registrado con el email: " + request.email());
	        }

	        if (maestroRepository.existsByTelefonoAndIdNot(request.telefono(), id)) {
	            throw new IllegalArgumentException(
	                    "Ya existe un Maestro registrado con el teléfono: " + request.telefono());
	        }
	    }
	

}
