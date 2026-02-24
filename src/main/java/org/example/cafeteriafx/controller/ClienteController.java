package org.example.cafeteriafx.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import java.io.IOException;

public class ClienteController {

    public void irCrearPedido(ActionEvent event) throws IOException {
        cambiar(event, "/org/example/cafeteriafx/CrearPedido.fxml");
    }

    public void volver(ActionEvent event) throws IOException {
        cambiar(event, "/org/example/cafeteriafx/principal.fxml");
    }

    private void cambiar(ActionEvent event, String ruta) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
        Scene scene = new Scene(loader.load());
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
    }
}