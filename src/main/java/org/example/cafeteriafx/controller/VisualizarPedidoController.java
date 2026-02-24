package org.example.cafeteriafx.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.paint.Color;
import org.example.cafeteriafx.model.*;

public class VisualizarPedidoController {

    @FXML private TableView<Pedido> tablaPedidos;
    @FXML private TableColumn<Pedido, String> colCliente;
    @FXML private TableColumn<Pedido, String> colTipo;
    @FXML private TableColumn<Pedido, String> colEstado;

    @FXML
    public void initialize() {

        colCliente.setCellValueFactory(new PropertyValueFactory<>("cliente"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipoCliente"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        colEstado.setCellFactory(column -> new TableCell<Pedido, String>() {
            @Override
            protected void updateItem(String estado, boolean empty) {
                super.updateItem(estado, empty);
                if (empty || estado == null) {
                    setText(null);
                } else {
                    setText(estado);
                    switch (estado) {
                        case "PENDIENTE":
                            setTextFill(Color.ORANGE);
                            break;
                        case "PREPARANDO":
                            setTextFill(Color.DARKBLUE);
                            break;
                        case "ENTREGADO":
                            setTextFill(Color.GREEN);
                            break;
                    }
                }
            }
        });

        tablaPedidos.setItems(SistemaCafeteria.getListaPedidos());
    }

    @FXML
    public void cambiarEstado() {
        Pedido seleccionado = tablaPedidos.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            seleccionado.cambiarEstado(EstadoPedido.PAGADO);
            tablaPedidos.refresh();
        }
    }

    public void volver(ActionEvent actionEvent) {
    }

}