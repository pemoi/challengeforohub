package com.alura.forohub.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TopicCreateRequest(
    @NotNull Long idUsuario,
    @NotBlank String titulo,
    @NotBlank String mensaje,
    @NotBlank String nombreCurso
) {}
