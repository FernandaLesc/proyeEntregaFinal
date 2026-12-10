package com.techlab.api_techlab.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.techlab.api_techlab.dto.PedidoResponse;
import com.techlab.api_techlab.dto.PedidoRequest;
import com.techlab.api_techlab.service.PedidoService;



import java.util.List;


@RestController 
@RequestMapping ("/pedidos") //ruta del controlador hacia pedidos
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService){
        this.pedidoService = pedidoService;
    }

    //POST: se agrega un pedido a la lista de pedidos
    @PostMapping 
    public ResponseEntity<PedidoResponse> crearPedido(@RequestBody PedidoRequest pedidoRequest){
        PedidoResponse nuevo = pedidoService.crear(pedidoRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo); //codigo 201
    }

    //GET: devuelve todos los pedidos de la base de datos
    @GetMapping
    public ResponseEntity<List<PedidoResponse>> listar() {
        return ResponseEntity.ok(pedidoService.listarTodos()); //codigo 200
    }

    //GET: devuelve un pedido por id
    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponse> obtener(@PathVariable int id) {
        return ResponseEntity.ok(pedidoService.obtenerPorId(id)); //codigo 200
    }
    
    
    

    
    
}
