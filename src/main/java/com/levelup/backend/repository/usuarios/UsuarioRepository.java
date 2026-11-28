package com.levelup.backend.repository.usuarios;

import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.levelup.backend.model.Usuario;

public interface UsuarioRepository extends MongoRepository<Usuario,String> {
    Optional<Usuario> findByCorreoIgnoreCase(String correo);
    boolean existsByCorreoIgnoreCase(String correo);
    Optional<Usuario> findByRefreshTokenHash(String refreshTokenHash);
}
