package com.alura.forohub.api.dto;

import java.time.LocalDateTime;

public record TopicResponse(
    Long id,
    String titulo,
    String mensaje,
    LocalDateTime fechaCreacion,
    String status,
    Long autorId,
    String autorNombre,
    String autorEmail,
    Long cursoId,
    String cursoNombre
) {}
