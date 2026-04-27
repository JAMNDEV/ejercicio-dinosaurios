package com.jamndev.dinosaurios.springboot.events;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * Listener de eventos del parque para monitoreo (patron Observer).
 */
@Component
public class EventoMonitoreoListener {
    private static final Logger LOGGER = LoggerFactory.getLogger(EventoMonitoreoListener.class);

    /**
     * Reacciona cada vez que se registra un evento del negocio.
     *
     * @param evento evento publicado por la aplicacion
     */
    @EventListener
    public void onEventoRegistrado(EventoRegistrado evento) {
        LOGGER.info("[{}] {}", evento.tipo(), evento.descripcion());
    }
}
