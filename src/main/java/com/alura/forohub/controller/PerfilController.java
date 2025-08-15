package com.alura.forohub.controller;

import com.alura.forohub.dto.perfil.PerfilResponseDTO;
import com.alura.forohub.entity.Perfil;
import com.alura.forohub.service.PerfilService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/perfiles")
@RequiredArgsConstructor
public class PerfilController {

    private final PerfilService perfilService;

    @GetMapping
    public List<PerfilResponseDTO> listarPerfiles() {
        return perfilService.listarPerfiles();
    }

    @PostMapping
    public PerfilResponseDTO crearPerfil(@RequestBody Perfil perfil) {
        return perfilService.crearPerfil(perfil);
    }
}