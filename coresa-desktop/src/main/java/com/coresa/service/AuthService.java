package com.coresa.service;

import com.coresa.model.Usuario;
import com.coresa.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Servicio encargado de la lógica de negocio para la autenticación.
 *
 * Esta clase se comunica con la capa de datos (UsuarioRepository)
 * para validar el inicio de sesión.
 */
@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;

    /**
     * Inyección de dependencias por constructor.
     * @param usuarioRepository Repositorio de la entidad Usuario.
     */
    public AuthService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Valida las credenciales ingresadas por el usuario contra la base de datos.
     * También verifica que el usuario se encuentre en estado 'Activo'.
     *
     * @param username nombre de usuario ingresado
     * @param password contraseña ingresada
     * @return un Optional con el usuario autenticado si las credenciales y el estado son correctos
     */
    public Optional<Usuario> login(String username, String password) {
        if (username == null || username.isBlank() || password == null || password.isBlank()) {
            return Optional.empty();
        }

        // Se busca al usuario por su nombre de usuario.
        return usuarioRepository.findByUsername(username)
                .filter(usuario -> {
                    // Validamos que la cuenta esté activa
                    if (!"Activo".equalsIgnoreCase(usuario.getEstado())) {
                        return false;
                    }
                    // Nota: En un entorno de producción, la contraseña debe ser validada con un PasswordEncoder (BCrypt, etc).
                    // Dado el nombre del campo (password_hash), aquí se asume que las contraseñas coinciden directamente.
                    return usuario.getPasswordHash().equals(password);
                });
    }
}
