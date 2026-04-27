package com.jamndev.dinosaurios.springboot.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

/**
 * Request para crear turistas por API.
 */
public record CrearTuristaRequest(
        @NotBlank(message = "El nombre es obligatorio")
        String nombre,
        @Min(value = 0, message = "El dinero no puede ser negativo")
        double dinero
) {
}
