package org.example.cafeteriafx.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ProductoController {

    @FXML
    private TextField txtNombreProducto;

    @FXML
    private TextField txtPrecio;

    @FXML
    private ComboBox<String> comboTipoProducto;

    @FXML
    private Label lblResultado;

    @FXML
    public void initialize() {
        comboTipoProducto.getItems().addAll("Bebida", "Comida", "Postre");
    }

    @FXML
    private void agregarProducto() {

        String nombre = txtNombreProducto.getText();
        String precio = txtPrecio.getText();

        if (nombre.isEmpty() || precio.isEmpty()) {
            lblResultado.setText("Completa todos los campos");
        } else {
            lblResultado.setText("Producto agregado correctamente");
        }
    }

    public void volver(ActionEvent actionEvent) {
    }
}