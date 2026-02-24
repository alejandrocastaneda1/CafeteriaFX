package org.example.cafeteriafx.model;

public class Empleado {

    private String id;
    private String nombre;
    private String puesto;

    public Empleado(String id, String nombre, String puesto) {
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
    }

    public void registrarVenta(Pedido pedido) {
        pedido.cambiarEstado(EstadoPedido.PAGADO);
        System.out.println("Venta registrada por: " + nombre);
    }
}