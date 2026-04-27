package com.jamndev.dinosaurios.springboot.repository;

import com.jamndev.dinosaurios.springboot.domain.DinosaurioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio JPA para dinosaurios.
 */
public interface DinosaurioRepository extends JpaRepository<DinosaurioEntity, Long> {
}
