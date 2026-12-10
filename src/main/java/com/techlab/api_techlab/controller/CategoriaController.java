package com.techlab.api_techlab.controller;

import java.util.List;
import com.techlab.api_techlab.model.Categoria;
import com.techlab.api_techlab.service.CategoriaService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping ("/categorias") //prefijo comun para todas las rutas del controlador


public class CategoriaController {

    private final CategoriaService categoriaService;

    
    public CategoriaController(CategoriaService categoriaService){
        this.categoriaService = categoriaService;
   
   
    }

    @GetMapping //listar todas las categorias
    public ResponseEntity<List<Categoria>> listarCategorias(){
        return ResponseEntity.ok(categoriaService.listarCategorias()); //responde por codigo 200
    }


}

