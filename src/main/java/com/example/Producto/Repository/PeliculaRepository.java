package com.example.Producto.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Producto.Entidades.Pelicula;

public interface PeliculaRepository extends JpaRepository<Pelicula, Integer> {

	List<Pelicula> findByActivoTrue(); // solo activas

}
