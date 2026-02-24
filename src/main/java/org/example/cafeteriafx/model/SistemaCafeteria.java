package org.example.cafeteriafx.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class SistemaCafeteria {

    private static final ObservableList<Pedido> listaPedidos =
            FXCollections.observableArrayList();

    public static ObservableList<Pedido> getListaPedidos() {
        return listaPedidos;
    }

    public static void agregarPedido(Pedido pedido) {
        listaPedidos.add(pedido);
    }
}