package org.example.javafx2;

import java.io.*;
import java.util.*;

public class GestorUsuario {
    private static final String ARCHIVO = "./usuarios.txt";
    public static String usuarioActual = "";
    public static Usuario perfilActual;

    /**
     * Registrar un nuevo usuario en el archivo.
     */
    public static void registrarUsuario(Usuario usuario) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARCHIVO, true))) {
            writer.write(usuario.serializar());
            writer.newLine();
        }
    }

    /**
     * Validar credenciales de login.
     * Si son correctas, carga el perfil completo en memoria.
     */
    public static boolean validarUsuario(String nombre, String contrasena) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(ARCHIVO))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] partes = linea.split(";");
                if (partes.length >= 2 && partes[0].equals(nombre) && partes[1].equals(contrasena)) {
                    usuarioActual = nombre;
                    perfilActual = new Usuario(
                            partes[0],
                            partes[1],
                            partes.length > 2 ? partes[2] : "",
                            partes.length > 3 ? partes[3] : "",
                            partes.length > 4 ? partes[4] : "",
                            partes.length > 5 ? partes[5] : ""
                    );
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Actualizar los datos del perfil de un usuario.
     * Reescribe la línea correspondiente en el archivo.
     */
    public static void actualizarPerfil(Usuario actualizado) throws IOException {
        List<String> lineas = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(ARCHIVO))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] partes = linea.split(";");
                if (partes.length >= 2 && partes[0].equals(actualizado.getNombre())) {
                    // Reemplazamos la línea con los datos actualizados
                    lineas.add(actualizado.serializar());
                } else {
                    lineas.add(linea);
                }
            }
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARCHIVO))) {
            for (String l : lineas) {
                writer.write(l);
                writer.newLine();
            }
        }

        perfilActual = actualizado;
    }
}