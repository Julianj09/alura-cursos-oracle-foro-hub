package com.alura.forohub.dto.usuario;

import jakarta.validation.constraints.*;

public record UsuarioRequestDTO(
        @NotBlank String nombre,
        @NotBlank @Email String correoElectronico,
        @NotBlank @Size(min = 6) String contrasena
) {}