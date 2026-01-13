package org.example.javafx2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;

public class GrabacionControler {

    @FXML
    private Label nombreUsuarioLabel;

    @FXML
    public void initialize() {
        // Mostrar el usuario actual en la cabecera
        nombreUsuarioLabel.setText(GestorUsuario.usuarioActual);
    }

    // Botón "Salir" en el encabezado → volver al Login
    @FXML
    private void irALogin(ActionEvent event) {
        Navegador.cambiarVista("/Login.fxml");
    }

    // Lógica propia de la grabación
    @FXML
    private void iniciarGrabacion() {
        System.out.println("Grabación iniciada");
    }

    @FXML
    private void detenerGrabacion() {
        System.out.println("Grabación detenida");
    }
}