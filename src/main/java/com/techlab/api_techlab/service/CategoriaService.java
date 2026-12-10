package com.techlab.api_techlab.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.techlab.api_techlab.model.Categoria;
import com.techlab.api_techlab.repository.CategoriaRepository;

@Service 
public class CategoriaService {
    
    private final CategoriaRepository repository; 

    public CategoriaService(CategoriaRepository repository){
        this.repository = repository;
    }
    //metodo que devuelve todas las categorias de la base de datos
    public List<Categoria> listarCategorias(){
        return repository.findAll();
    }
}
