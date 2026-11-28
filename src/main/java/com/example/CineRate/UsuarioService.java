package com.example.CineRate;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario registrar(Usuario usuario) {
        if (usuario.getNombre() == null || usuario.getNombre().isBlank()
                || usuario.getEmail() == null || usuario.getEmail().isBlank()
                || usuario.getContrasena() == null || usuario.getContrasena().isBlank()) {
            throw new IllegalArgumentException("Nombre, email y contrasena son obligatorios");
        }

        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new IllegalStateException("El email ya esta registrado");
        }

        usuario.setId(null);
        usuario.setRol(Rol.USUARIO);
        usuario.setContrasena(passwordEncoder.encode(usuario.getContrasena()));
        return usuarioRepository.save(usuario);
    }

    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    public boolean contrasenaCorrecta(String contrasenaPlana, Usuario usuario) {
        return passwordEncoder.matches(contrasenaPlana, usuario.getContrasena());
    }
}

