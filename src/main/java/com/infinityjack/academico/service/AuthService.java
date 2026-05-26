package com.infinityjack.academico.service;

import com.infinityjack.academico.dto.AuthResponse;
import com.infinityjack.academico.dto.LoginRequest;
import com.infinityjack.academico.entity.Usuario;
import com.infinityjack.academico.repository.UsuarioRepository;
import com.infinityjack.academico.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public AuthResponse login(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByUsername(request.getUsername()).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!passwordEncoder.matches(request.getPassword(), usuario.getPassword())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        String token = jwtService.generarToken(usuario.getUsername(), usuario.getRol().name());
        return respuesta(token, usuario);
    }

    public AuthResponse me(String username) {
        Usuario usuario = usuarioRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        return respuesta(null, usuario);
    }

    private AuthResponse respuesta(String token, Usuario usuario) {
        return new AuthResponse(token, usuario.getId(), usuario.getNombre(), usuario.getUsername(), usuario.getRol().name(), usuario.getDireccion(), usuario.getTelefono(), usuario.getFotoUrl());
    }
}
