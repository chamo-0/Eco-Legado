package org.example.javafx2;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.media.*;
import javafx.stage.FileChooser;
import javafx.scene.media.MediaView;
import java.io.File;

public class EditorControler {

    // Botones principales
    @FXML private Button btnImportar;
    @FXML private Button btnExportar;
    @FXML private Button btnPlay;
    @FXML private Button btnPause;
    @FXML private Button btnStop;
    @FXML private Button btnCortar;
    @FXML private Button btnCopiar;
    @FXML private Button btnPegar;
    @FXML private Button btnEliminar;
    @FXML private Button btnSalir;

    // Controles multimedia
    @FXML private Slider sliderVolumen;
    @FXML private ListView<String> listaArchivos;
    @FXML private ListView<String> lineaTiempo;
    @FXML private MediaView mediaPreview;

    // Propiedades del video
    @FXML private Label nombreVideoLabel;
    @FXML private Label duracionLabel;
    @FXML private Label resolucionLabel;
    @FXML private Label fpsLabel;
    @FXML private Label formatoLabel;

    // Encabezado
    @FXML private Label nombreUsuarioLabel;

    private MediaPlayer mediaPlayer;
    private File archivoActual;

    @FXML
    public void initialize() {
        // Mostrar nombre del usuario en el encabezado
        Usuario u = GestorUsuario.perfilActual;
        if (u != null) {
            nombreUsuarioLabel.setText(u.getNombre());
        }

        // Control de volumen
        sliderVolumen.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (mediaPlayer != null) {
                mediaPlayer.setVolume(newVal.doubleValue() / 100.0);
            }
        });
    }

    @FXML
    private void irALogin(ActionEvent event) {
        GestorUsuario.usuarioActual = "";
        GestorUsuario.perfilActual = null;
        Navegador.cambiarVista("/Login.fxml");
    }

    @FXML
    private void btnImportar() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Seleccionar archivo multimedia");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Archivos de video", "*.mp4", "*.mov", "*.avi")
        );
        File archivo = fileChooser.showOpenDialog(null);
        if (archivo != null) {
            archivoActual = archivo;
            listaArchivos.getItems().add(archivo.getName());
            lineaTiempo.getItems().add("Clip: " + archivo.getName());

            Media media = new Media(archivo.toURI().toString());
            mediaPlayer = new MediaPlayer(media);
            mediaPreview.setMediaPlayer(mediaPlayer);

            actualizarPropiedades(archivo);
        }
    }

    @FXML
    private void btnExportar() {
        mostrarAlerta(Alert.AlertType.INFORMATION, "Exportación", "Proyecto exportado correctamente.");
    }

    @FXML
    private void btnPlay() {
        if (mediaPlayer != null) mediaPlayer.play();
    }

    @FXML
    private void btnPause() {
        if (mediaPlayer != null) mediaPlayer.pause();
    }

    @FXML
    private void btnStop() {
        if (mediaPlayer != null) mediaPlayer.stop();
    }

    @FXML
    private void btnCortar() {
        mostrarAlerta(Alert.AlertType.INFORMATION, "Edición", "Clip cortado.");
    }

    @FXML
    private void btnCopiar() {
        mostrarAlerta(Alert.AlertType.INFORMATION, "Edición", "Clip copiado.");
    }

    @FXML
    private void btnPegar() {
        mostrarAlerta(Alert.AlertType.INFORMATION, "Edición", "Clip pegado.");
    }

    @FXML
    private void btnEliminar() {
        String seleccionado = lineaTiempo.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            lineaTiempo.getItems().remove(seleccionado);
            mostrarAlerta(Alert.AlertType.INFORMATION, "Edición", "Clip eliminado.");
        }
    }

    private void actualizarPropiedades(File archivo) {
        nombreVideoLabel.setText("Nombre del video: " + archivo.getName());
        duracionLabel.setText("Duración: 00:00");
        resolucionLabel.setText("Resolución: 1280x720");
        fpsLabel.setText("FPS: 30");
        formatoLabel.setText("Formato: MP4");
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}