package com.alura.forohub.service;

import com.alura.forohub.dto.auth.LoginRequestDTO;
import com.alura.forohub.dto.auth.TokenResponseDTO;
import com.alura.forohub.entity.Usuario;
import com.alura.forohub.entity.Perfil;
import com.alura.forohub.repository.UsuarioRepository;
import com.alura.forohub.repository.PerfilRepository;
import com.alura.forohub.security.TokenService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final PerfilRepository perfilRepository;

    public AuthService(AuthenticationManager authenticationManager,
                       TokenService tokenService,
                       UsuarioRepository usuarioRepository,
                       PasswordEncoder passwordEncoder,
                       PerfilRepository perfilRepository) {
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.perfilRepository = perfilRepository;
    }

    public TokenResponseDTO login(LoginRequestDTO dto) {
        var authToken = new UsernamePasswordAuthenticationToken(dto.correo(), dto.contrasena());
        var auth = authenticationManager.authenticate(authToken);
        String subject = ((org.springframework.security.core.userdetails.UserDetails) auth.getPrincipal()).getUsername();
        String token = tokenService.generarToken(subject);
        return new TokenResponseDTO(token);
    }

    public Usuario registrarUsuario(Usuario usuario) {
        if (usuarioRepository.findByCorreoElectronico(usuario.getCorreoElectronico()).isPresent()) {
            throw new IllegalArgumentException("El correo electrónico ya está registrado.");
        }

        usuario.setContrasena(passwordEncoder.encode(usuario.getContrasena()));

        // Asignar perfil ROLE_USER por defecto
        Perfil perfilUsuario = perfilRepository.findByNombre("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Perfil ROLE_USER no encontrado"));
        usuario.setPerfiles(Collections.singletonList(perfilUsuario));

        return usuarioRepository.save(usuario);
    }
}