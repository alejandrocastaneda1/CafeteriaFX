package org.example.cafeteriafx.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import java.io.IOException;
import org.example.cafeteriafx.model.*;

public class PedidoController {

    @FXML private TextField txtNombre;
    @FXML private ComboBox<String> comboTipo;
    @FXML private Label lblSugerencia;

    @FXML
    public void initialize() {
        comboTipo.getItems().addAll("Primera vez", "Frecuente", "VIP");
    }

    @FXML
    public void mostrarSugerencia() {
        String tipo = comboTipo.getValue();
        if (tipo == null) return;

        switch (tipo) {
            case "Primera vez":
                lblSugerencia.setText("Te recomendamos un combo clásico ☕");
                break;
            case "Frecuente":
                lblSugerencia.setText("¿Tu café favorito de siempre? ☕✨");
                break;
            case "VIP":
                lblSugerencia.setText("Tenemos una bebida especial premium 👑");
                break;
        }
    }

    @FXML
    public void crearPedido() {
        SistemaCafeteria.agregarPedido(
                new Pedido(txtNombre.getText(), comboTipo.getValue())
        );
        lblSugerencia.setText("Pedido creado con éxito 🎉");
    }

    @FXML
    public void volver(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/cafeteriafx/ClienteMenu.fxml"));
        Scene scene = new Scene(loader.load());
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
    }
}