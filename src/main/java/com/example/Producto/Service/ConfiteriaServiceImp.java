package com.example.Producto.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Producto.Repository.*;
import com.example.Producto.Entidades.Confiteria;
import com.example.Producto.Entidades.Pelicula;
import com.example.Producto.DTO.*;

@Service
public class ConfiteriaServiceImp implements ConfiteriaService {

    @Autowired
    private ConfiteriaRepository confiteriaRepository;


	@Override
	public Confiteria agregarConfiteria(ConfiteriaDTO confiteriaDTO) throws Exception {
	    Confiteria confiteria = confiteriaDTO.toEntity();  
	    return confiteriaRepository.save(confiteria);   
	}

	
    @Override
    public List<Confiteria> listarConfiteria() throws Exception {
        return confiteriaRepository.findAll();
    }

    @Override
    public void eliminarConfiteria(int id) throws Exception {
        if (!confiteriaRepository.existsById(id)) {
            throw new Exception("No se encontró producto de confiteira con id: " + id);
        }
        confiteriaRepository.deleteById(id);
    }
    
    
    @Override
    public Confiteria buscarConfiteriaPorId(int id) throws Exception {
        Optional<Confiteria> confiteria = confiteriaRepository.findById(id);
        return confiteria.orElse(null);  // Devuelve null si no existe
    }


}
