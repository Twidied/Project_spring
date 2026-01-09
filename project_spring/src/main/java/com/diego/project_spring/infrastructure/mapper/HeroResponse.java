package com.diego.project_spring.infrastructure.mapper;

import java.time.LocalDateTime;

public record HeroResponse(
    String nombre,
    Integer nivel,
    LocalDateTime creadoEl
) {
    
}
