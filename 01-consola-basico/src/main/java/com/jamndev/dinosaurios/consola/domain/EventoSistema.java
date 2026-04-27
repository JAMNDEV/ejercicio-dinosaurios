package com.jamndev.dinosaurios.consola.domain;

import com.jamndev.dinosaurios.consola.enums.TipoEvento;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * DTO simple para registrar eventos de simulacion.
 */
public class EventoSistema {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

    private final LocalTime hora;
    private final TipoEvento tipo;
    private final String descripcion;

    /**
     * Crea un evento con marca de tiempo actual.
     *
     * @param tipo tipo del evento
     * @param descripcion detalle textual del evento
     */
    public EventoSistema(TipoEvento tipo, String descripcion) {
        this.hora = LocalTime.now();
        this.tipo = tipo;
        this.descripcion = descripcion;
    }

    public LocalTime getHora() {
        return hora;
    }

    public TipoEvento getTipo() {
        return tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Formatea el evento para la salida de consola.
     *
     * @return linea lista para imprimir
     */
    public String formatear() {
        return "[" + hora.format(FORMATTER) + "] " + tipo + " -> " + descripcion;
    }
}
