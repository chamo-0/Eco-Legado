package org.example.javafx2;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Circle;

import java.io.IOException;

public class PerfilControler {

    @FXML private TextField nombreField;
    @FXML private TextField emailField;
    @FXML private TextField ubicacionField;
    @FXML private ComboBox<String> especialidadBox;
    @FXML private TextArea biografiaArea;
    @FXML private ListView<String> tecnicasList;
    @FXML private ListView<String> reaccionesList;
    @FXML private Button btnEditar;
    @FXML private Button btnGuardar;
    @FXML private Label nombreUsuarioLabel;
    @FXML private ImageView fotoPerfil;

    @FXML
    public void initialize() {
        Usuario u = GestorUsuario.perfilActual;
        if (u != null) {
            nombreUsuarioLabel.setText(u.getNombre());
            nombreField.setText(u.getNombre());
            emailField.setText(u.getEmail());
            ubicacionField.setText(u.getUbicacion());
            especialidadBox.getItems().addAll("Tejedor", "Ceramista", "Carpintero", "Otro");
            especialidadBox.setValue(u.getEspecialidad());
            biografiaArea.setText(u.getBiografia());

            // Imagen de perfil
            Image imagen = new Image("file:perfil.png", 60, 60, true, true);
            fotoPerfil.setImage(imagen);
            Circle clip = new Circle(30, 30, 30);
            fotoPerfil.setClip(clip);
        }


        // Desactivar edición al inicio
        nombreField.setDisable(true);
        emailField.setDisable(true);
        ubicacionField.setDisable(true);
        especialidadBox.setDisable(true);
        biografiaArea.setDisable(true);
        btnGuardar.setDisable(true);

        tecnicasList.getItems().addAll("Técnica de tejido en palma", "Cerámica tradicional");
        reaccionesList.getItems().addAll("👍 20 me gusta", "💬 5 comentarios");
    }
    @FXML
    private void irALogin(ActionEvent event) {
        Navegador.cambiarVista("/Login.fxml");
    }

    @FXML
    private void activarEdicion() {
        nombreField.setDisable(false);
        emailField.setDisable(false);
        ubicacionField.setDisable(false);
        especialidadBox.setDisable(false);
        biografiaArea.setDisable(false);
        btnGuardar.setDisable(false);
    }

    @FXML
    private void guardarPerfil() {
        String nombre = nombreField.getText().trim();
        String email = emailField.getText().trim();
        String ubicacion = ubicacionField.getText().trim();
        String especialidad = especialidadBox.getValue();
        String biografia = biografiaArea.getText().trim();

        if (nombre.isEmpty() || email.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Campos obligatorios", "Nombre y correo electrónico son requeridos.");
            return;
        }

        if (!email.contains("@")) {
            mostrarAlerta(Alert.AlertType.ERROR, "Correo inválido", "El correo debe contener '@'.");
            return;
        }

        Usuario actualizado = new Usuario(
                nombre,
                GestorUsuario.perfilActual.getContrasena(),
                email,
                ubicacion,
                especialidad,
                biografia
        );

        try {
            GestorUsuario.actualizarPerfil(actualizado);
            mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Perfil guardado correctamente.");
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo guardar el perfil.");
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}