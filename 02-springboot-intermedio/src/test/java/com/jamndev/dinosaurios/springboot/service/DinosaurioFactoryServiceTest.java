package com.jamndev.dinosaurios.springboot.service;

import com.jamndev.dinosaurios.springboot.domain.DinosaurioEntity;
import com.jamndev.dinosaurios.springboot.enums.TamanoDinosaurio;
import com.jamndev.dinosaurios.springboot.enums.TipoDinosaurio;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Pruebas unitarias del factory de dinosaurios.
 */
class DinosaurioFactoryServiceTest {

    private final DinosaurioFactoryService factoryService = new DinosaurioFactoryService();

    /**
     * Valida que carnivoros arrancan con agresividad superior.
     */
    @Test
    void debeCrearCarnivoroConAgresividadAlta() {
        DinosaurioEntity entity = factoryService.crear("D-001", "Raptor", TipoDinosaurio.CARNIVORO, TamanoDinosaurio.GRANDE);

        Assertions.assertEquals(TipoDinosaurio.CARNIVORO, entity.getTipo());
        Assertions.assertEquals(35, entity.getAgresividad());
        Assertions.assertEquals(TamanoDinosaurio.GRANDE, entity.getTamano());
    }

    /**
     * Valida valor por defecto de tamaño cuando no viene en request.
     */
    @Test
    void debeUsarTamanoMedianoSiNoSeRecibeTamano() {
        DinosaurioEntity entity = factoryService.crear("D-002", "Trike", TipoDinosaurio.HERBIVORO, null);

        Assertions.assertEquals(TamanoDinosaurio.MEDIANO, entity.getTamano());
        Assertions.assertEquals(15, entity.getAgresividad());
    }
}
