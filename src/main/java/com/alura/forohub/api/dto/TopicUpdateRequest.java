package com.alura.forohub.api.dto;

public record TopicUpdateRequest(
    String titulo,
    String mensaje,
    String status,
    String nombreCurso
) {}
