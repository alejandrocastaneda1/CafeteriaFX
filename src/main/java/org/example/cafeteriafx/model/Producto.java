package org.example.cafeteriafx.model;

public class Producto {

    private String nombre;
    private double precio;
    private TipoProducto tipo;

    public Producto(String nombre, double precio, TipoProducto tipo) {
        this.nombre = nombre;
        this.precio = precio;
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public TipoProducto getTipo() {
        return tipo;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}