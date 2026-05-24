package com.coresa.repository.memory;

import com.coresa.model.Usuario;
import com.coresa.repository.UsuarioRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Implementación temporal en memoria del repositorio de usuarios.
 *
 * Esta clase permite probar el login sin depender todavía de una base de datos.
 */
@Repository
public class UsuarioMemoryRepository implements UsuarioRepository {

    private final List<Usuario> usuarios = List.of(
            new Usuario("admin", "1234", "Administrador CORESA", "ADMINISTRADOR"),
            new Usuario("cajero", "1234", "Cajero Principal", "CAJERO")
    );

    @Override
    public Optional<Usuario> findByUsername(String username) {
        if (username == null) {
            return Optional.empty();
        }

        return usuarios.stream()
                .filter(usuario -> usuario.getUsername().equalsIgnoreCase(username.trim()))
                .findFirst();
    }
}
