package com.example.Producto.Service;

import java.util.List;
import com.example.Producto.Entidades.Pelicula;
import com.example.Producto.DTO.*;

public interface PeliculaService {

    List<Pelicula> listarPeliculas() throws Exception;
    
	public Pelicula agregarPelicula(PeliculaDTO peliculaDTO ) throws Exception;

    Pelicula buscarPeliculaPorId(int id) throws Exception;  // <-- Nuevo método
	
	public void eliminarPelicula(int id) throws Exception;

	// Interface
	Pelicula desactivarPelicula(int id) throws Exception;
	Pelicula activarPelicula(int id) throws Exception;


}
