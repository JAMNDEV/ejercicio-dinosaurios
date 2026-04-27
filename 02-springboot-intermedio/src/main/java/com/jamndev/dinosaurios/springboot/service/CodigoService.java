package com.jamndev.dinosaurios.springboot.service;

import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Generador de codigos de negocio para entidades.
 */
@Service
public class CodigoService {
    private final AtomicInteger secTurista = new AtomicInteger(1);
    private final AtomicInteger secDino = new AtomicInteger(1);

    /**
     * Genera codigo para turista.
     *
     * @return codigo tipo T-001
     */
    public String siguienteTurista() {
        return String.format("T-%03d", secTurista.getAndIncrement());
    }

    /**
     * Genera codigo para dinosaurio.
     *
     * @return codigo tipo D-001
     */
    public String siguienteDinosaurio() {
        return String.format("D-%03d", secDino.getAndIncrement());
    }
}
