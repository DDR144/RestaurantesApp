package com.example.restaurantesapp;

public class Restaurante {
    private int id;
    private String nombre;
    private String categoria;
    private float puntuacion;
    private String direccion;
    private String telefono;
    private String descripcion;
    // For simplicity, we will store image resource names or paths as a comma-separated string or just use placeholders
    private String imagenes; 

    public Restaurante() {
    }

    public Restaurante(int id, String nombre, String categoria, float puntuacion, String direccion, String telefono, String descripcion, String imagenes) {
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.puntuacion = puntuacion;
        this.direccion = direccion;
        this.telefono = telefono;
        this.descripcion = descripcion;
        this.imagenes = imagenes;
    }

    public Restaurante(String nombre, String categoria, float puntuacion, String direccion, String telefono, String descripcion, String imagenes) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.puntuacion = puntuacion;
        this.direccion = direccion;
        this.telefono = telefono;
        this.descripcion = descripcion;
        this.imagenes = imagenes;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public float getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(float puntuacion) {
        this.puntuacion = puntuacion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getImagenes() {
        return imagenes;
    }

    public void setImagenes(String imagenes) {
        this.imagenes = imagenes;
    }
}
