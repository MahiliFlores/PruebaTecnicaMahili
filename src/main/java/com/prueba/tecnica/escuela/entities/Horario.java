package com.prueba.tecnica.escuela.entities;

import com.prueba.tecnica.escuela.enums.DiasSemana;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "HORARIOS")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Horario {
	
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "ID_HORARIO")
	    private Long id;

	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "ID_GRUPO", nullable = false)
	    private Grupo grupo;

	    @Column(name = "DIA", nullable = false)
	    @Enumerated(EnumType.STRING)
	    private DiasSemana dia;

	    @Column(name = "HORA_INICIO", nullable = false, length = 5)
	    private String horaInicio;

	    @Column(name = "HORA_FIN", nullable = false, length = 5)
	    private String horaFin;


}
