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
@Table(name = "MAESTROS")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter

public class Maestro {
	
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "ID_MAESTRO")
	    private Long id;

	    @Column(name = "NOMBRE", length = 50, nullable = false)
	    private String nombre;

	    @Column(name = "APELLIDO_PATERNO", length = 50, nullable = false)
	    private String apellidoPaterno;

	    @Column(name = "APELLIDO_MATERNO", length = 50, nullable = false)
	    private String apellidoMaterno;

	    @Column(name = "EMAIL", length = 100, nullable = false, unique = true)
	    private String email;

	    @Column(name = "TELEFONO", length = 10, nullable = false, unique = true)
	    private String telefono;

	    @Builder.Default // <-- Agrega esto
	    @OneToMany(mappedBy = "maestro")
	    private List<Grupo> grupos = new ArrayList<>();

}
