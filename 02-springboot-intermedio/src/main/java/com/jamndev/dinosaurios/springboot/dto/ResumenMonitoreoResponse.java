package com.jamndev.dinosaurios.springboot.dto;

/**
 * Resumen del estado actual del parque.
 */
public record ResumenMonitoreoResponse(
        long turistasActivos,
        long dinosauriosTotales,
        long dinosauriosAgresivos,
        long dinosauriosEscapados,
        int energiaDisponible,
        long eventosActivos
) {
}
