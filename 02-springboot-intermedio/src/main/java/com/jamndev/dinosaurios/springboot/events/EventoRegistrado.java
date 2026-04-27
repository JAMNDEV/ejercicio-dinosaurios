package com.jamndev.dinosaurios.springboot.events;

import com.jamndev.dinosaurios.springboot.enums.TipoEvento;

import java.time.LocalDateTime;

/**
 * Evento de aplicacion para notificar nuevo evento de negocio.
 */
public record EventoRegistrado(
        TipoEvento tipo,
        String descripcion,
        LocalDateTime fechaHora
) {
}
