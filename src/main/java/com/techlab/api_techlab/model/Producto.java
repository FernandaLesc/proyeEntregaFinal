package com.techlab.api_techlab.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;


//clase que representa el/los productos
@Entity /*clase se corresponde con la tabla de la base de datos */
public class Producto {


    @Id /* campo que representa la clave primaria */
    @GeneratedValue(strategy = GenerationType.IDENTITY) /* estrategia de generación del valor */
    private int id;
    private String name;
    private BigDecimal precio;
    private int stock;


    @ManyToOne /*relación muchos a uno con la clase Categoria*/
    @JoinColumn (name = "categoria_id") /*nombre de la columna que representa la relación*/
    private Categoria categoria;

    //constructor sin id: se asigna mediante funcionalidad, no por eleccion del usuario
    public Producto(String name, BigDecimal precio, int stock, Categoria categoria){

        this.name = name;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;

    }
    //constructor vacio util para crear un producto
    public Producto (){

    }

    //getters y setters de atributos privados
    public int getId() {
        
        return id;
    }
    public void setId(int id) {

        this.id = id;
    }
    public String getName() {

        return name;
    }
    public void setName(String name) {

        this.name = name;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        String nombreCategoria = (categoria != null) ? categoria.getName() : "sin categoría";
        return "ID: " + id +
                " | " + name +
                " | $" + precio +
                " | Stock: " + stock +
                " | Categoría: " + nombreCategoria;
    }

    public void mostrar() {
        System.out.println(this);
    }

}