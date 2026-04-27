package com.jamndev.dinosaurios.springboot.repository;

import com.jamndev.dinosaurios.springboot.domain.TuristaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio JPA para turistas.
 */
public interface TuristaRepository extends JpaRepository<TuristaEntity, Long> {
}
