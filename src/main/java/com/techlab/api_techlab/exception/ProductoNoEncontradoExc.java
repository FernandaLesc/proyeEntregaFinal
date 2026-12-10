package com.techlab.api_techlab.exception;

// Exception para cuando no se encuentra un producto en el sistema 
public class ProductoNoEncontradoExc extends RuntimeException{
    
    public ProductoNoEncontradoExc(String message) {
        super(message);
    }
    
}