package com.techlab.api_techlab.util;

import java.math.BigDecimal;

//import com.techlab.api_techlab.exception.StockInsuficienteExc;

public class Validador {
    // Validar que el nombre no sea nulo o vacío
    public static void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
    }
    
    // Validar que el precio cumpla las condiciones de obligatorio y no sea negativo
    public static void validarPrecio(BigDecimal precio) {
        if (precio == null) {
            throw new IllegalArgumentException("El precio es obligatorio.");
        }
        // compareTo devuelve un número negativo si precio es menor que cero
        if (precio.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
    }
    // Validar que el stock no sea negativo
    public static void validarStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
    }
}