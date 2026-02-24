package org.example.cafeteriafx.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import java.io.IOException;

public class EmpleadoController {

    public void irVisualizarPedidos(ActionEvent event) throws IOException {
        cambiar(event, "/org/example/cafeteriafx/visualizarPedido.fxml");
    }

    public void irAgregarProducto(ActionEvent event) throws IOException {
        cambiar(event, "/org/example/cafeteriafx/AgregarProducto.fxml");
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