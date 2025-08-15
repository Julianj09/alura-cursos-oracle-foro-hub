package com.alura.forohub.dto.usuario;

import java.util.List;

public record UsuarioResponseDTO(
        Long id,
        String nombre,
        String correoElectronico,
        List<String> perfiles
) {}