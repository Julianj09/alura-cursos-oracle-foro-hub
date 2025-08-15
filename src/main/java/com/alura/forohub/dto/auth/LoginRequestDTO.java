package com.alura.forohub.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequestDTO(
        @Email(message = "Correo inválido") String correo,
        @NotBlank(message = "La contraseña es obligatoria") String contrasena
) {}
