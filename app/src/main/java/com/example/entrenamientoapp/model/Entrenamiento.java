package com.example.entrenamientoapp.model;

import java.io.Serializable;

public class Entrenamiento implements Serializable {
    private int id;
    private String nombre;
    private String descripcion;
    private int imagenId;
    private String tipo;

    public Entrenamiento(int id, String nombre, String descripcion, int imagenId, String tipo) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.imagenId = imagenId;
        this.tipo = tipo;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public int getImagenId() { return imagenId; }
    public void setImagenId(int imagenId) { this.imagenId = imagenId; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
}