package com.techlab.api_techlab.exception;


// Exception para cuando no hay suficiente stock de un producto (o el mismo es negativo)
public class StockInsuficienteExc extends RuntimeException {
    public StockInsuficienteExc(String message) {
        super(message);
    }
}