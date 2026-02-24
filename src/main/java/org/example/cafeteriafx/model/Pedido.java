package org.example.cafeteriafx.model;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Pedido {

    private final StringProperty cliente;
    private final StringProperty tipoCliente;
    private final StringProperty estado;

    public Pedido(String cliente, String tipoCliente) {
        this.cliente = new SimpleStringProperty(cliente);
        this.tipoCliente = new SimpleStringProperty(tipoCliente);
        this.estado = new SimpleStringProperty("PENDIENTE");
    }

    public String getCliente() { return cliente.get(); }
    public StringProperty clienteProperty() { return cliente; }

    public String getTipoCliente() { return tipoCliente.get(); }
    public StringProperty tipoClienteProperty() { return tipoCliente; }

    public String getEstado() { return estado.get(); }
    public StringProperty estadoProperty() { return estado; }

    public void cambiarEstado(EstadoPedido pagado) {
        switch (estado.get()) {
            case "PENDIENTE":
                estado.set("PREPARANDO");
                break;
            case "PREPARANDO":
                estado.set("ENTREGADO");
                break;
        }
    }
}