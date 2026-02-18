package com.prueba.tecnica.escuela.services.horarios;

import java.time.LocalTime;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.prueba.tecnica.escuela.dto.horarios.HorarioRequest;
import com.prueba.tecnica.escuela.dto.horarios.HorarioResponse;
import com.prueba.tecnica.escuela.entities.Aula;
import com.prueba.tecnica.escuela.entities.Grupo;
import com.prueba.tecnica.escuela.entities.Horario;
import com.prueba.tecnica.escuela.enums.DiasSemana;
import com.prueba.tecnica.escuela.mappers.HorarioMapper;
import com.prueba.tecnica.escuela.repositories.GrupoRepository;
import com.prueba.tecnica.escuela.repositories.HorarioRespository;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Transactional
@AllArgsConstructor
@Slf4j
public class HorarioServiceImpl implements HorarioService {
	
	
	  private final HorarioRespository horarioRespository;
	    private final GrupoRepository grupoRepository;
	    private final HorarioMapper horarioMapper;
	    
	    
	    
		@Override
		@Transactional(readOnly = true)
		public List<HorarioResponse> listar() {
			  log.info("Listado de todos los horarios solicitado");
		      return horarioRespository.findAll().stream()
		      .map(horarioMapper::entityToResponse).toList();
		}
		     
		
		@Override
	    @Transactional(readOnly = true)
		public HorarioResponse obtenerPorId(Long id) {
			return horarioMapper.entityToResponse(getHorarioOrThrow(id));
		}
		
		
		@Override
		public HorarioResponse registrar(HorarioRequest request) {
			log.info("Registrando nuevo horario");

	        DiasSemana dia = DiasSemana.fromDescripcion(request.dia());
	        Grupo grupo = getGrupoOrThrow(request.idGrupo());

	        validarHorario(request.horaInicio(), request.horaFin());
	        validarConflictos(grupo, dia, request.horaInicio(), request.horaFin(), null);

	        Horario horario = horarioRespository.save(horarioMapper.requestToEntity(request, dia, grupo));

	        log.info("Nuevo horario registrado: {}",
	                String.join(" ", horario.getDia().getDescripcion(),
	                        horario.getHoraInicio(), horario.getHoraFin()));
	        return horarioMapper.entityToResponse(horario);
		}
		
		
		@Override
		public HorarioResponse actualizar(HorarioRequest request, Long id) {
			 log.info("Actualizando horario con id: {}", id);

		        Horario horario = getHorarioOrThrow(id);
		        DiasSemana dia = DiasSemana.fromDescripcion(request.dia());
		        Grupo grupo = getGrupoOrThrow(request.idGrupo());

		        validarHorario(request.horaInicio(), request.horaFin());
		        validarConflictos(grupo, dia, request.horaInicio(), request.horaFin(), id);

		        horario.setDia(dia);
		        horario.setHoraInicio(request.horaInicio());
		        horario.setHoraFin(request.horaFin());
		        horario.setGrupo(grupo);

		        log.info("Horario actualizado: {}",
		                String.join(" ", horario.getDia().getDescripcion(),
		                        horario.getHoraInicio(), horario.getHoraFin()));
		        return horarioMapper.entityToResponse(horario);
		}
		
		
		
		@Override
		public void eliminar(Long id) {
			 log.info("Eliminando horario con id: {}", id);
		        Horario horario = getHorarioOrThrow(id);
		        horarioRespository.delete(horario);
		        log.info("Horario eliminado con id: {}", id);
			
		}
		
		
		//AUXILIARES
		

	    private Horario getHorarioOrThrow(Long id) {
	        return horarioRespository.findById(id).orElseThrow(() ->
	                new NoSuchElementException("Grupo no encontrado con el id: " + id));
	    }

	    private Grupo getGrupoOrThrow(Long id) {
	        log.info("Buscando grupo con el id: {}", id);
	        return grupoRepository.findById(id).orElseThrow(() ->
	                new NoSuchElementException("Grupo no encontrado con el id: " + id));
	    }

	    private LocalTime parseHora(String hora) {
	        return LocalTime.parse(hora);
	    }

	    private void validarHorario(String horaInicio, String horaFin) {
	        LocalTime inicio = parseHora(horaInicio);
	        LocalTime fin = parseHora(horaFin);

	        if (inicio.equals(fin)) {
	            throw new IllegalArgumentException(
	                    "La hora de inicio no puede ser igual a la hora fin");
	        }

	        if (inicio.isAfter(fin)) {
	            throw new IllegalArgumentException(
	                    "La hora de inicio no puede ser después de la hora fin");
	        }
	    }

	    private void validarConflictos(Grupo grupo, DiasSemana dia,
	                                   String horaInicio, String horaFin,
	                                   Long idActual) {

	        validarConflictoGrupo(grupo, dia, horaInicio, horaFin, idActual);
	        validarConflictoAula(grupo.getAula(), dia, horaInicio, horaFin, idActual);
	    }

	    private void validarConflictoGrupo(Grupo grupo, DiasSemana dia,
	                                       String horaInicio, String horaFin,
	                                       Long idActual) {

	        List<Horario> horarios =
	                horarioRespository.findByGrupoIdAndDia(grupo.getId(), dia);

	        validarTraslapes(horarios, horaInicio, horaFin, idActual,
	                "El grupo ya tiene un horario registrado en ese rango.");
	    }

	    private void validarConflictoAula(Aula aula, DiasSemana dia,
	                                      String horaInicio, String horaFin,
	                                      Long idActual) {

	        List<Horario> horarios =
	                horarioRespository.findByGrupoAulaIdAndDia(aula.getId(), dia);

	        validarTraslapes(horarios, horaInicio, horaFin, idActual,
	                "El aula " + aula.getNombre() + " ya está ocupada en ese horario.");
	    }

	    private void validarTraslapes(List<Horario> horarios,
	                                  String horaInicio, String horaFin,
	                                  Long idActual,
	                                  String mensajeError) {

	        LocalTime inicioNuevo = parseHora(horaInicio);
	        LocalTime finNuevo = parseHora(horaFin);

	        for (Horario h : horarios) {

	            if (h.getId().equals(idActual)) continue;

	            LocalTime inicioExistente = parseHora(h.getHoraInicio());
	            LocalTime finExistente = parseHora(h.getHoraFin());

	            if (inicioNuevo.isBefore(finExistente) &&
	                    finNuevo.isAfter(inicioExistente)) {

	                throw new IllegalArgumentException(mensajeError);
	            }
	        }
	    }
	    
	    

}
