package org.example.cafeteriafx.model;

import java.util.ArrayList;
import java.util.List;

public class Cliente {

    private String id;
    private String nombre;
    private TipoCliente tipo;
    private List<Pedido> pedidos;

    public Cliente(String id, String nombre, TipoCliente tipo) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.pedidos = new ArrayList<>();
    }

    public void agregarPedido(Pedido pedido) {
        pedidos.add(pedido);
    }

    public List<Pedido> obtenerPedidos() {
        return pedidos;
    }

    public String getNombre() {
        return nombre;
    }
}