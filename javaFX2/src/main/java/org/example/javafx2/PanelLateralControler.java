package org.example.javafx2;

import javafx.fxml.FXML;

public class PanelLateralControler {
    @FXML
    private void irInicio() {
        Navegador.cambiarVista("/Inicio.fxml");
    }

    @FXML
    private void irGrabacion() {
        Navegador.cambiarVista("/Grabacion.fxml");
    }

    @FXML
    private void irPerfil() {
        Navegador.cambiarVista("/Perfil.fxml");
    }

    @FXML
    private void irBiblioteca() {
        Navegador.cambiarVista("/Biblioteca.fxml");
    }

    @FXML
    private void irComunidad() {
        Navegador.cambiarVista("/Comunidad.fxml");
    }

    @FXML
    private void irCaptura() {
        Navegador.cambiarVista("/Captura.fxml");
    }
    @FXML
    private void irEditor(){
        Navegador.cambiarVista("/Editor.fxml");
    }
}

