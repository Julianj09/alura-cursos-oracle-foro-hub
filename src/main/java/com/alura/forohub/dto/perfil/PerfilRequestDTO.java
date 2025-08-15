package com.alura.forohub.dto.perfil;

import jakarta.validation.constraints.NotBlank;

public record PerfilRequestDTO(
        @NotBlank String nombre
) {}