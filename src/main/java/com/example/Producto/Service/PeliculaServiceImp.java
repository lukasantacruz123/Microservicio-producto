package com.example.Producto.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Producto.Entidades.Pelicula;
import com.example.Producto.Repository.PeliculaRepository;
import com.example.Producto.DTO.*;

@Service
public class PeliculaServiceImp implements PeliculaService {

    @Autowired
    private PeliculaRepository peliculaRepository;


	@Override
	public Pelicula agregarPelicula(PeliculaDTO peliculaDTO) throws Exception {
	    Pelicula pelicula = peliculaDTO.toEntity();  
	    return peliculaRepository.save(pelicula);   
	}

	
    @Override
    public List<Pelicula> listarPeliculas() throws Exception {
        return peliculaRepository.findAll();
    }
    
    @Override
    public Pelicula buscarPeliculaPorId(int id) throws Exception {
        Optional<Pelicula> pelicula = peliculaRepository.findById(id);
        return pelicula.orElse(null);  // Devuelve null si no existe
    }

    @Override
    public void eliminarPelicula(int id) throws Exception {
        if (!peliculaRepository.existsById(id)) {
            throw new Exception("No se encontró la película con id: " + id);
        }
        peliculaRepository.deleteById(id);
    }

    public Pelicula desactivarPelicula(int id) throws Exception {
        Pelicula pelicula = buscarPeliculaPorId(id);
        if (pelicula != null) {
            pelicula.setActivo(false);
            return peliculaRepository.save(pelicula);
        } else {
            throw new Exception("Película no encontrada");
        }
    }

    public Pelicula activarPelicula(int id) throws Exception {
        Pelicula pelicula = buscarPeliculaPorId(id);
        if (pelicula != null) {
            pelicula.setActivo(true);
            return peliculaRepository.save(pelicula);
        } else {
            throw new Exception("Película no encontrada");
        }
    }

    

}
