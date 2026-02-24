package org.example.cafeteriafx.model;

import java.util.ArrayList;
import java.util.List;

public class Cafeteria {

    private String nombre;
    private String nit;
    private List<Producto> productos;
    private List<Cliente> clientes;
    private List<Empleado> empleados;

    public Cafeteria(String nombre, String nit) {
        this.nombre = nombre;
        this.nit = nit;
        this.productos = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.empleados = new ArrayList<>();
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public void agregarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public void agregarEmpleado(Empleado empleado) {
        empleados.add(empleado);
    }
}