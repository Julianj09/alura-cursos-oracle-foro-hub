package com.alura.forohub.dto.topico;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TopicoRequestDTO(
        @NotBlank(message = "El título es obligatorio") String titulo,
        @NotBlank(message = "El mensaje es obligatorio") String mensaje,
        @NotNull(message = "El autorId es obligatorio") Long autorId,
        @NotNull(message = "El cursoId es obligatorio") Long cursoId
) {}
