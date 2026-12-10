package com.techlab.api_techlab.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity //clase que representa la categoria de un producto
public class Categoria {
    
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY) //generacion del valor
    private int id;
    private String name;

    public Categoria(){

    }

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
}
