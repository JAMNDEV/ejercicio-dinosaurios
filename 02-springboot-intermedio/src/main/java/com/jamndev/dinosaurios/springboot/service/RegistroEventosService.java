package com.jamndev.dinosaurios.springboot.service;

import com.jamndev.dinosaurios.springboot.domain.EventoEntity;
import com.jamndev.dinosaurios.springboot.enums.TipoEvento;
import com.jamndev.dinosaurios.springboot.events.EventoRegistrado;
import com.jamndev.dinosaurios.springboot.repository.EventoRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Servicio para registrar y consultar eventos del parque.
 */
@Service
public class RegistroEventosService {
    private final EventoRepository eventoRepository;
    private final ApplicationEventPublisher publisher;

    /**
     * Constructor con dependencias de persistencia y eventos.
     *
     * @param eventoRepository repositorio de bitacora
     * @param publisher publicador de eventos de aplicacion
     */
    public RegistroEventosService(EventoRepository eventoRepository, ApplicationEventPublisher publisher) {
        this.eventoRepository = eventoRepository;
        this.publisher = publisher;
    }

    /**
     * Registra un evento en base de datos y lo publica para listeners.
     *
     * @param tipo tipo del evento
     * @param descripcion detalle del evento
     */
    public void registrar(TipoEvento tipo, String descripcion) {
        EventoEntity entity = new EventoEntity();
        entity.setFechaHora(LocalDateTime.now());
        entity.setTipo(tipo);
        entity.setDescripcion(descripcion);
        eventoRepository.save(entity);

        publisher.publishEvent(new EventoRegistrado(tipo, descripcion, entity.getFechaHora()));
    }

    /**
     * Obtiene ultimos eventos para visualizacion.
     *
     * @param limite cantidad maxima a devolver
     * @return lista de eventos descendente por fecha
     */
    public List<EventoEntity> ultimos(int limite) {
        return eventoRepository.findByOrderByFechaHoraDesc(PageRequest.of(0, Math.max(1, limite)));
    }

    /**
     * Cuenta total de eventos en bitacora.
     *
     * @return total de eventos
     */
    public long totalEventos() {
        return eventoRepository.count();
    }
}
