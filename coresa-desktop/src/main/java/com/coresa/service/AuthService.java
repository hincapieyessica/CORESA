package com.coresa.service;

import com.coresa.model.Usuario;
import com.coresa.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Servicio encargado de validar el inicio de sesión.
 *
 * Esta clase hace parte de la capa de servicios del backend interno.
 */
@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;

    public AuthService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Valida las credenciales ingresadas por el usuario.
     *
     * @param username nombre de usuario
     * @param password contraseña
     * @return usuario autenticado si las credenciales son correctas
     */
    public Optional<Usuario> login(String username, String password) {
        if (username == null || username.isBlank() || password == null || password.isBlank()) {
            return Optional.empty();
        }

        return usuarioRepository.findByUsername(username)
                .filter(usuario -> usuario.getPassword().equals(password));
    }
}
