package com.example.Producto.Service;

import java.util.List;

import com.example.Producto.DTO.*;
import com.example.Producto.Entidades.*;

public interface ConfiteriaService {
	
    List<Confiteria> listarConfiteria() throws Exception;
    
	public Confiteria agregarConfiteria(ConfiteriaDTO confiteriaDTO ) throws Exception;

	public void eliminarConfiteria(int id) throws Exception;

    Confiteria buscarConfiteriaPorId(int id) throws Exception;  // <-- Nuevo método
}
