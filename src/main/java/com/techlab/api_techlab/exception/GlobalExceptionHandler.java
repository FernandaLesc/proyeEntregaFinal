package com.techlab.api_techlab.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice  //clase que maneja las excepciones de manera global para todos los controladores
public class GlobalExceptionHandler {
    //si metodo de un controlador lanza una excepcion ProductoNoEncontradoExc, este metodo devuelve un ResponseEntity con el mensaje de error y el codigo 404 (NOT FOUND)
    @ExceptionHandler(ProductoNoEncontradoExc.class) 
    public ResponseEntity<String> manejarProductoNoEncontrado(ProductoNoEncontradoExc e){
        System.out.println(e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }
    //si metodo de un controlador lanza una excepcion StockInsuficienteExc, este metodo devuelve un ResponseEntity con el mensaje de error y el codigo 400 (BAD REQUEST)
    @ExceptionHandler (StockInsuficienteExc.class)
    public ResponseEntity<String> manejarStockInsuficiente(StockInsuficienteExc e){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }
    //si metodo de un controlador lanza una excepcion ProductoDuplicadoExc, este metodo devuelve un ResponseEntity con el mensaje de error y el codigo 409 (CONFLICT)
    @ExceptionHandler (ProductoDuplicadoExc.class)
    public ResponseEntity<String> manejarProductoDuplicado(ProductoDuplicadoExc e){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    }
}
