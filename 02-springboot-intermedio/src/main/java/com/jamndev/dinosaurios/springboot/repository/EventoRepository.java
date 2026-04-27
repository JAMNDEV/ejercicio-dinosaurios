package com.jamndev.dinosaurios.springboot.repository;

import com.jamndev.dinosaurios.springboot.domain.EventoEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repositorio JPA para eventos de simulacion.
 */
public interface EventoRepository extends JpaRepository<EventoEntity, Long> {

    /**
     * Consulta eventos ordenados por fecha descendente con limite.
     *
     * @param pageable limite de resultados
     * @return lista de eventos
     */
    List<EventoEntity> findByOrderByFechaHoraDesc(Pageable pageable);
}
