package com.jamndev.dinosaurios.springboot.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Pruebas unitarias del singleton de energia.
 */
class SistemaEnergiaTest {

    /**
     * Valida que el consumo y recuperacion se mantengan entre 0 y 100.
     */
    @Test
    void debeRespetarLimitesDeEnergia() {
        SistemaEnergia energia = SistemaEnergia.getInstance();

        energia.reiniciar(50);
        energia.consumir(60);
        Assertions.assertEquals(0, energia.getNivel());

        energia.recuperar(170);
        Assertions.assertEquals(100, energia.getNivel());
    }
}
