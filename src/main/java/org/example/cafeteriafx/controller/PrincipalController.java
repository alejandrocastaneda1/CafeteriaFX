package org.example.cafeteriafx.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import java.io.IOException;

public class PrincipalController {

    public void irCliente(ActionEvent event) throws IOException {
        cambiarEscena(event, "/org/example/cafeteriafx/clienteMenu.fxml");
    }

    public void irEmpleado(ActionEvent event) throws IOException {
        cambiarEscena(event, "/org/example/cafeteriafx/MenuEmpleado.fxml");
    }

    private void cambiarEscena(ActionEvent event, String ruta) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
        Scene scene = new Scene(loader.load());
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }
}