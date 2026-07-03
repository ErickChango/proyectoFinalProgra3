package com.codehub.controller;

import com.codehub.model.Usuario;
import com.codehub.repository.UsuarioRepository;
import com.codehub.security.JwtUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class AuthController {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@Valid @RequestBody Usuario usuario) {
        Map<String, String> response = new HashMap<>();

        if (usuarioRepository.existsByUsername(usuario.getUsername())) {
            response.put("error", "El username ya existe");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            response.put("error", "El email ya está registrado");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));

        if (usuario.getRol() == null) {
            usuario.setRol(Usuario.Rol.USER);
        }

        usuarioRepository.save(usuario);
        response.put("mensaje", "Usuario registrado exitosamente");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody Map<String, String> credentials) {
        Map<String, String> response = new HashMap<>();

        String username = credentials.get("username");
        String password = credentials.get("password");

        Usuario usuario = usuarioRepository.findByUsername(username).orElse(null);

        if (usuario == null || !passwordEncoder.matches(password, usuario.getPassword())) {
            response.put("error", "Credenciales inválidas");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }

        String token = jwtUtil.generateToken(usuario.getUsername(), usuario.getRol().name());
        response.put("token", token);
        response.put("username", usuario.getUsername());
        response.put("rol", usuario.getRol().name());
        return ResponseEntity.ok(response);
    }
}
