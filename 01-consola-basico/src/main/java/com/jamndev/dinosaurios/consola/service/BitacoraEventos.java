package com.jamndev.dinosaurios.consola.service;

import com.jamndev.dinosaurios.consola.domain.EventoSistema;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Singleton encargado de registrar eventos del sistema.
 */
public final class BitacoraEventos {
    private static final BitacoraEventos INSTANCE = new BitacoraEventos();

    private final List<EventoSistema> eventos;

    private BitacoraEventos() {
        this.eventos = new ArrayList<>();
    }

    /**
     * Entrega la instancia unica de bitacora.
     *
     * @return singleton de bitacora
     */
    public static BitacoraEventos getInstance() {
        return INSTANCE;
    }

    /**
     * Agrega un evento a la bitacora.
     *
     * @param evento evento registrado
     */
    public void registrar(EventoSistema evento) {
        eventos.add(evento);
    }

    /**
     * Consulta inmutable de eventos.
     *
     * @return lista de eventos registrada
     */
    public List<EventoSistema> listar() {
        return Collections.unmodifiableList(eventos);
    }

    /**
     * Limpia eventos de la bitacora.
     */
    public void limpiar() {
        eventos.clear();
    }
}
