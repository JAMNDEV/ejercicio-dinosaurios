package com.jamndev.dinosaurios.consola.domain;

import com.jamndev.dinosaurios.consola.enums.EstadoDinosaurio;
import com.jamndev.dinosaurios.consola.enums.TamanoDinosaurio;
import com.jamndev.dinosaurios.consola.enums.TipoDinosaurio;

import java.util.Random;

/**
 * Dinosaurio herbivoro con riesgo menor de agresividad.
 */
public class Herbivoro extends Dinosaurio {

    /**
     * Constructor concreto de herbivoro.
     *
     * @param id id del dinosaurio
     * @param nombre nombre del dinosaurio
     * @param tamano tamaño
     */
    public Herbivoro(String id, String nombre, TamanoDinosaurio tamano) {
        super(id, nombre, TipoDinosaurio.HERBIVORO, tamano);
        setAgresividad(15);
    }

    @Override
    public void actualizarComportamiento(Random random) {
        setHambre(getHambre() + random.nextInt(14));
        setAgresividad(getAgresividad() + random.nextInt(12));
        if (getAgresividad() > 80) {
            setEstado(EstadoDinosaurio.AGRESIVO);
        } else {
            setEstado(EstadoDinosaurio.CALMO);
        }
    }
}
