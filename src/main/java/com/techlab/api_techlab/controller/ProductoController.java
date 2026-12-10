package com.techlab.api_techlab.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.techlab.api_techlab.dto.ProductoConCategoria;
import com.techlab.api_techlab.model.Producto;
import com.techlab.api_techlab.service.ProductoService;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



/*creamos un controlador REST */
@RestController //contiene los endpoints//
@RequestMapping ("/productos") //prefijo comun para todas las rutas del controlador 
public class ProductoController {

    private final ProductoService productoService;

    //unico constructor que inyecta el servicio de productos
    public ProductoController(ProductoService productoService){
        this.productoService = productoService;

    }

    /*ENDPOINTS*/

    //GET: devuelve todos los productos 
    @GetMapping //listar todos los productos
    public ResponseEntity<List<Producto>> listar(){
        return ResponseEntity.ok(productoService.listarTodos());
    }

    //GET: devuelve todos los productos de una categoria. Este endpoint no tira excepción si no hay productos en la categoria, simplemente devuelve una lista vacia
    @GetMapping("/categoria/{categoria}") //listar productos por categoria
    public ResponseEntity<List<Producto>> listarPorCategoria(@PathVariable String categoria){
        return ResponseEntity.ok(productoService.listarPorCategoria(categoria));
        
    }
    

    //GET: devuelve un producto por id. Este endpoint tira excepción si no hay un producto con ese id
    @GetMapping("/{id}") //listar un producto por id.CODIGO 200: ok    
    public ResponseEntity<Producto> buscarPorId(@PathVariable int id){
        return ResponseEntity.ok(productoService.buscarPorId(id)); //responde por 200
       
    }


    //POST: se agrega un producto a la lista de productos
    @PostMapping //crea nuevo recurso.CODIGO 201: nuevo recurso creado
    public ResponseEntity<Producto> crear(@RequestBody Producto p){  //REQUESTBODY: convierte el json recibido de un cliente en un objeto de tipo Producto
        Producto nuevo = productoService.guardar(p);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo); //responde por 201
    }
    
    //PUT: actualiza un producto existente y su informacion 
    @PutMapping("/{id}") //actualiza un producto existente.CODIGO 200: ok
    public ResponseEntity<Producto> actualizar(@PathVariable int id, @RequestBody Producto datos){
        return ResponseEntity.ok(productoService.actualizar(id, datos));
    }  

    //DELETE: elimina un producto y su informacion. La respuesta no tiene cuerpo
    @DeleteMapping("/{id}") //elimina un producto existente.CODIGO 204: exitoso y no content
    public ResponseEntity<Void> eliminar(@PathVariable int id){
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();  
        
    
    }

    // GET: /productos/nombre=xxx
    @GetMapping(params = "nombre")
    public ResponseEntity<List<Producto>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(productoService.buscarPorNombre(nombre));
    }

    // GET: /productos/valor-inventario
    @GetMapping("/valor-inventario")
    public ResponseEntity<BigDecimal> valorInventario() {
        return ResponseEntity.ok(productoService.calcularValorInventario());
    }

    // GET /productos/con-categoria
    @GetMapping("/con-categoria")
    public ResponseEntity<List<ProductoConCategoria>> listarConCategoria() {
        return ResponseEntity.ok(productoService.listarConCategoria());
    }
}  