package org.example.javafx2;

public class Usuario {
    private String nombre;
    private String contrasena;
    private String email;
    private String ubicacion;
    private String especialidad;
    private String biografia;

    public Usuario(String nombre, String contrasena) {
        this.nombre = nombre;
        this.contrasena = contrasena;
    }

    // Constructor completo para perfil
    public Usuario(String nombre, String contrasena, String email, String ubicacion, String especialidad, String biografia) {
        this.nombre = nombre;
        this.contrasena = contrasena;
        this.email = email;
        this.ubicacion = ubicacion;
        this.especialidad = especialidad;
        this.biografia = biografia;
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getContrasena() { return contrasena; }
    public String getEmail() { return email; }
    public String getUbicacion() { return ubicacion; }
    public String getEspecialidad() { return especialidad; }
    public String getBiografia() { return biografia; }

    // Para guardar en archivo
    public String serializar() {
        return nombre + ";" + contrasena + ";" + nullSafe(email) + ";" + nullSafe(ubicacion) + ";" + nullSafe(especialidad) + ";" + nullSafe(biografia);
    }

    private String nullSafe(String campo) {
        return campo == null ? "" : campo.replace(";", ",");
    }
}