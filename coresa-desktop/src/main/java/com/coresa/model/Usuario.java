package com.coresa.model;

/**
 * Modelo que representa un usuario del sistema CORESA.
 *
 * Esta clase pertenece a la capa Model dentro de la arquitectura MVC.
 */
public class Usuario {

    private final String username;
    private final String password;
    private final String nombreCompleto;
    private final String rol;

    public Usuario(String username, String password, String nombreCompleto, String rol) {
        this.username = username;
        this.password = password;
        this.nombreCompleto = nombreCompleto;
        this.rol = rol;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getRol() {
        return rol;
    }
}
