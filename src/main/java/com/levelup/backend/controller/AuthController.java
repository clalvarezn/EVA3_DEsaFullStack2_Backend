
package com.levelup.backend.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.levelup.backend.service.AuthService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/auth")
@Tag(
    name = "Autenticación",
    description = "Inicio de sesión y administración de usuarios"
)
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/login")
    @Operation(summary = "Iniciar sesión y obtener JWT")
    public AuthService.AuthResponse login(
            @Valid @RequestBody LoginRequest r) {
        return service.login(r.correo(), r.password());
    }

    @PostMapping("/refresh")
    @Operation(summary = "Renovar JWT de acceso usando un token de renovación")
    public AuthService.AuthResponse renovar(@Valid @RequestBody RefreshRequest r) {
        return service.renovar(r.refreshToken());
    }

    @PostMapping("/logout")
    @Operation(summary = "Cerrar sesión y revocar el token de renovación")
    public ResponseEntity<Void> logout(@Valid @RequestBody RefreshRequest r) {
        service.cerrarSesion(r.refreshToken());
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/usuarios")
    @Operation(
        summary = "Crear usuario ADMIN o VENDEDOR (solo ADMIN)",
        security = @SecurityRequirement(name = "bearerAuth")
    )
    public ResponseEntity<UserResponse> crear(
            @Valid @RequestBody CreateUserRequest r) {

        var u = service.crearUsuario(
            r.correo(),
            r.password(),
            r.rol()
        );

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(new UserResponse(
                u.getId(),
                u.getCorreo(),
                u.getRol(),
                u.isActivo()
            ));
    }

    public record LoginRequest(
        @NotBlank @Email String correo,
        @NotBlank String password
    ) {}

    public record RefreshRequest(@NotBlank String refreshToken) {}

    public record CreateUserRequest(
        @NotBlank @Email String correo,
        @NotBlank @Size(min = 10) String password,
        @NotBlank String rol
    ) {}

    public record UserResponse(
        String id,
        String correo,
        String rol,
        boolean activo
    ) {}
}
