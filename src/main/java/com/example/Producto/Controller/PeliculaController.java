package com.example.Producto.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.Producto.Entidades.Pelicula;
import com.example.Producto.Service.PeliculaService;
import com.example.Producto.DTO.PeliculaDTO;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/pelicula")
@CrossOrigin(origins = "http://localhost:4200")
public class PeliculaController {

    @Autowired
    private PeliculaService peliculaService;

    // ✅ Agregar película
    @PostMapping("/agregar")
    public ResponseEntity<PeliculaDTO> persistirPelicula(@Valid @RequestBody PeliculaDTO peliculaDTO) throws Exception {
        peliculaService.agregarPelicula(peliculaDTO);
        return new ResponseEntity<>(peliculaDTO, HttpStatus.CREATED);
    }

    // ✅ Listar todas
    @GetMapping("/mostrar")
    public ResponseEntity<List<Pelicula>> getPeliculas() throws Exception {
        List<Pelicula> peliculas = peliculaService.listarPeliculas();
        return new ResponseEntity<>(peliculas, HttpStatus.OK);
    }

    // ✅ Buscar por ID
    @GetMapping("/mostrar/{id}")
    public ResponseEntity<Pelicula> getPeliculaPorId(@PathVariable int id) throws Exception {
        Pelicula pelicula = peliculaService.buscarPeliculaPorId(id);
        if (pelicula != null) {
            return new ResponseEntity<>(pelicula, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // ✅ Eliminar
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminarPelicula(@PathVariable int id) throws Exception {
        peliculaService.eliminarPelicula(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // 🔴 Desactivar película
    @PutMapping("/desactivar/{id}")
    public ResponseEntity<Pelicula> desactivarPelicula(@PathVariable int id) throws Exception {
        Pelicula peliActualizada = peliculaService.desactivarPelicula(id);
        return new ResponseEntity<>(peliActualizada, HttpStatus.OK);
    }

    // 🟢 Activar película
    @PutMapping("/activar/{id}")
    public ResponseEntity<Pelicula> activarPelicula(@PathVariable int id) throws Exception {
        Pelicula peliActualizada = peliculaService.activarPelicula(id);
        return new ResponseEntity<>(peliActualizada, HttpStatus.OK);
    }
}
