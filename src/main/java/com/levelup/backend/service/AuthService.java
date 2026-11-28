package com.levelup.backend.service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import java.util.Locale;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.levelup.backend.model.Usuario;
import com.levelup.backend.repository.usuarios.UsuarioRepository;
import com.levelup.backend.security.JwtService;

@Service
public class AuthService {
    private final UsuarioRepository repo;
    private final PasswordEncoder encoder;
    private final JwtService jwt;
    private final long sessionDurationSeconds;
    private final SecureRandom secureRandom = new SecureRandom();

    public AuthService(UsuarioRepository repo, PasswordEncoder encoder, JwtService jwt,
                       @Value("${app.auth.session-duration-seconds:28800}") long sessionDurationSeconds) {
        this.repo = repo;
        this.encoder = encoder;
        this.jwt = jwt;
        if (sessionDurationSeconds < jwt.getExpirationSeconds()) {
            throw new IllegalStateException("La sesión máxima debe ser igual o superior a la duración del JWT de acceso.");
        }
        this.sessionDurationSeconds = sessionDurationSeconds;
    }

    public AuthResponse login(String correo, String password) {
        Usuario u = repo.findByCorreoIgnoreCase(correo.trim())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales incorrectas."));
        if (!u.isActivo() || !encoder.matches(password, u.getPasswordHash())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales incorrectas.");
        }
        Instant sessionExpiresAt = Instant.now().plusSeconds(sessionDurationSeconds);
        return emitirCredenciales(u, sessionExpiresAt);
    }

    public AuthResponse renovar(String refreshToken) {
        if (refreshToken == null || refreshToken.isBlank()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Token de renovación inválido o vencido.");
        }
        Usuario u = repo.findByRefreshTokenHash(hash(refreshToken))
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Token de renovación inválido o vencido."));
        Instant expiresAt = u.getRefreshTokenExpiresAt();
        if (!u.isActivo() || expiresAt == null || !expiresAt.isAfter(Instant.now())) {
            revocar(u);
            repo.save(u);
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "La sesión expiró. Inicia sesión nuevamente.");
        }
        return emitirCredenciales(u, expiresAt);
    }

    public void cerrarSesion(String refreshToken) {
        if (refreshToken == null || refreshToken.isBlank()) return;
        repo.findByRefreshTokenHash(hash(refreshToken)).ifPresent(u -> {
            revocar(u);
            repo.save(u);
        });
    }

    private AuthResponse emitirCredenciales(Usuario u, Instant sessionExpiresAt) {
        String refreshToken = generarRefreshToken();
        u.setRefreshTokenHash(hash(refreshToken));
        u.setRefreshTokenExpiresAt(sessionExpiresAt);
        repo.save(u);
        long remaining = Math.max(0, sessionExpiresAt.getEpochSecond() - Instant.now().getEpochSecond());
        return new AuthResponse(jwt.generar(u.getCorreo(), u.getRol()), refreshToken,
            u.getCorreo(), u.getRol(), jwt.getExpirationSeconds(), remaining, sessionExpiresAt.toString());
    }

    private void revocar(Usuario u) {
        u.setRefreshTokenHash(null);
        u.setRefreshTokenExpiresAt(null);
    }

    private String generarRefreshToken() {
        byte[] bytes = new byte[48];
        secureRandom.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    private String hash(String value) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(value.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(digest);
        } catch (Exception ex) {
            throw new IllegalStateException("No fue posible procesar el token de renovación.", ex);
        }
    }

    public Usuario crearUsuario(String correo, String password, String rol) {
        String email = correo == null ? "" : correo.trim().toLowerCase(Locale.ROOT);
        if (email.isBlank() || password == null || password.length() < 10)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Correo obligatorio y contraseña de al menos 10 caracteres.");
        if (!"ADMIN".equals(rol) && !"VENDEDOR".equals(rol))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Rol no válido.");
        if (repo.existsByCorreoIgnoreCase(email))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un usuario con ese correo.");
        Usuario u = new Usuario();
        u.setCorreo(email); u.setPasswordHash(encoder.encode(password)); u.setRol(rol); u.setActivo(true);
        return repo.save(u);
    }

    public record AuthResponse(String token, String refreshToken, String correo, String rol,
                               long expiresIn, long sessionExpiresIn, String sessionExpiresAt) {}
}
