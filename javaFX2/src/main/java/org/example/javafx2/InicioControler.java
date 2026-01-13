package org.example.javafx2;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.event.ActionEvent;
import javafx.scene.control.Label;

public class InicioControler {

    @FXML
    private Button btnGrabacion;

    @FXML
    private Button btnSalir;

    @FXML
    private void irALogin(ActionEvent event) {
        Navegador.cambiarVista("/Login.fxml");
    }

    @FXML
    private Label nombreUsuarioLabel;

    @FXML
    public void initialize() {
        nombreUsuarioLabel.setText(GestorUsuario.usuarioActual);
    }

}