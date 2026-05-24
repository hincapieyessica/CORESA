package com.coresa.repository;

import com.coresa.model.Usuario;

import java.util.Optional;

/**
 * Contrato de acceso a datos para usuarios.
 *
 * En una versión futura, esta interfaz puede implementarse usando MySQL,
 * JPA o cualquier otro mecanismo de persistencia.
 */
public interface UsuarioRepository {

    Optional<Usuario> findByUsername(String username);
}
