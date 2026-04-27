package com.jamndev.dinosaurios.springboot.dto;

import com.jamndev.dinosaurios.springboot.enums.TamanoDinosaurio;
import com.jamndev.dinosaurios.springboot.enums.TipoDinosaurio;
import jakarta.validation.constraints.NotNull;

/**
 * Request para crear dinosaurios por API.
 */
public record CrearDinosaurioRequest(
        String nombre,
        @NotNull(message = "El tipo es obligatorio")
        TipoDinosaurio tipo,
        TamanoDinosaurio tamano
) {
}
