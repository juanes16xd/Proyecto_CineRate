package com.example.CineRate;

import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/usuarios")
@Tag(name = "Usuarios", description = "Registro e inicio de sesión de usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/registro")
    @Operation(summary = "Registrar un usuario",
            description = "Crea una cuenta con rol USUARIO y guarda la contraseña hasheada con BCrypt.")
    public ResponseEntity<?> registrar(@RequestBody Usuario usuario) {
        try {
            Usuario guardado = usuarioService.registrar(usuario);
            return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/login")
    @Operation(summary = "Iniciar sesión",
            description = "Verifica el email y compara la contraseña con el hash guardado.")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        if (request.email() == null || request.contrasena() == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Email y contrasena son obligatorios"));
        }

        Optional<Usuario> encontrado = usuarioService.buscarPorEmail(request.email());
        if (encontrado.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Usuario no encontrado"));
        }

        Usuario usuario = encontrado.get();
        if (!usuarioService.contrasenaCorrecta(request.contrasena(), usuario)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Credenciales invalidas"));
        }

        return ResponseEntity.ok(Map.of(
                "mensaje", "Login exitoso",
                "id", usuario.getId(),
                "nombre", usuario.getNombre(),
                "email", usuario.getEmail(),
                "rol", usuario.getRol()));
    }
}