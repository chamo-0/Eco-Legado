package org.example.javafx2;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;

import java.io.IOException;

public class LoginControler {

    @FXML
    private TextField usuarioField;

    @FXML
    private PasswordField contrasenaField;

    @FXML
    private CheckBox recordarmeCheck;

    @FXML
    private Button btnEntrar;


    @FXML
    private void irAInicio(ActionEvent event) throws IOException {
        String usuario = usuarioField.getText().trim();
        String contrasena = contrasenaField.getText().trim();

        if (usuario.isEmpty() || contrasena.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Campos vacíos", "Debes ingresar usuario y contraseña.");
            return;
        }

        if (GestorUsuario.validarUsuario(usuario, contrasena)) {
            Navegador.cambiarVista("/Inicio.fxml");
        } else {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de acceso", "Usuario o contraseña incorrectos.");
        }
    }


    @FXML
    private void registrarse(ActionEvent event) {
        String usuario = usuarioField.getText().trim();
        String contrasena = contrasenaField.getText().trim();

        if (usuario.isEmpty() || contrasena.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Campos vacíos", "Debes ingresar usuario y contraseña.");
            return;
        }

        try {
            GestorUsuario.registrarUsuario(new Usuario(usuario, contrasena));
            mostrarAlerta(Alert.AlertType.INFORMATION, "Registro exitoso", "Usuario registrado correctamente.");
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo guardar el usuario.");
        }
    }


    @FXML
    private void recuperarContrasena(ActionEvent event) {
        mostrarAlerta(Alert.AlertType.INFORMATION, "Recuperación", "Funcionalidad no implementada aún.");
    }


    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}