package com.example.Producto.Entidades;

import org.springframework.web.bind.annotation.CrossOrigin;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
@CrossOrigin(origins = "http://localhost:4200") // importante para permitir Angular
public class Pelicula {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(name = "titulo")
	private String titulo;

	@Column(name = "genero")
	private String genero;

	@Column(name = "duracion")
	private String duracion;

	@Column(name = "director")
	private String director;

    private boolean activo = true; // 🔹 Nuevo campo

	
	public Pelicula( String titulo, String genero, String duracion, String director) {
		super();
		this.titulo = titulo;
		this.genero = genero;
		this.duracion = duracion;
		this.director = director;
	}
	
	
	public Pelicula() {
		
	}
}

