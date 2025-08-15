package com.alura.forohub.controller;

import com.alura.forohub.dto.auth.LoginRequestDTO;
import com.alura.forohub.dto.auth.TokenResponseDTO;
import com.alura.forohub.entity.Usuario;
import com.alura.forohub.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponseDTO> login(@Valid @RequestBody LoginRequestDTO dto) {
        return ResponseEntity.ok(authService.login(dto));
    }

    @PostMapping("/register")
    public ResponseEntity<Usuario> registrar(@Valid @RequestBody Usuario usuario) {
        Usuario creado = authService.registrarUsuario(usuario);
        return ResponseEntity.status(201).body(creado);
    }
}
