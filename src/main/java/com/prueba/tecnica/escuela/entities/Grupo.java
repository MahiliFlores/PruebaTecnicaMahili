package com.prueba.tecnica.escuela.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "GRUPOS")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class Grupo {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "ID_GRUPO")
	    private Long id;

	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "ID_CURSO", nullable = false)
	    private Curso curso;

	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "ID_MAESTRO", nullable = false)
	    private Maestro maestro;

	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "ID_AULA", nullable = false)
	    private Aula aula;

	    @Column(name = "PERIODO", length = 20, nullable = false)
	    private String periodo;

	    @OneToMany(mappedBy = "grupo")
	    private List<Inscripcion> inscripciones = new ArrayList<>();

	    @OneToMany(mappedBy = "grupo")
	    private List<Horario> horarios = new ArrayList<>();
	

}
