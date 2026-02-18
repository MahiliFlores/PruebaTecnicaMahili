package com.prueba.tecnica.escuela.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "INSCRIPCIONES")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class Inscripcion {
	
	
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "ID_INSCRIPCION")
	    private Long id;

	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "ID_ALUMNO", nullable = false)
	    private Alumno alumno;

	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "ID_GRUPO", nullable = false)
	    private Grupo grupo;

	    @Column(name = "FECHA_INSCRIPCION")
	    private LocalDate fechaInscripcion;

	    @OneToOne(mappedBy = "inscripcion", fetch = FetchType.LAZY)
	    private Calificacion calificacion;

}
