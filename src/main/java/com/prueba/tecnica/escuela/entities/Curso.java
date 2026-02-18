package com.prueba.tecnica.escuela.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "CURSOS")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class Curso {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "ID_CURSO")
	    private Long id;

	    @Column(name = "NOMBRE", length = 100, nullable = false, unique = true)
	    private String nombre;

	    @Column(name = "DESCRIPCION", length = 200)
	    private String descripcion;

	    @Column(name = "CREDITOS", nullable = false)
	    private Integer creditos;

	    @OneToMany(mappedBy = "curso")
	    private List<Grupo> grupos = new ArrayList<>();
	
	
	

}
