package com.jamndev.dinosaurios.consola.domain;

import com.jamndev.dinosaurios.consola.enums.EstadoDinosaurio;
import com.jamndev.dinosaurios.consola.enums.TamanoDinosaurio;
import com.jamndev.dinosaurios.consola.enums.TipoDinosaurio;

import java.util.Random;

/**
 * Dinosaurio carnivoro con tendencia mayor a agresividad.
 */
public class Carnivoro extends Dinosaurio {

    /**
     * Constructor concreto de carnivoro.
     *
     * @param id id del dinosaurio
     * @param nombre nombre del dinosaurio
     * @param tamano tamaño
     */
    public Carnivoro(String id, String nombre, TamanoDinosaurio tamano) {
        super(id, nombre, TipoDinosaurio.CARNIVORO, tamano);
        setAgresividad(35);
    }

    @Override
    public void actualizarComportamiento(Random random) {
        setHambre(getHambre() + random.nextInt(18));
        setAgresividad(getAgresividad() + random.nextInt(22));
        if (getAgresividad() > 70 || getHambre() > 75) {
            setEstado(EstadoDinosaurio.AGRESIVO);
        } else {
            setEstado(EstadoDinosaurio.CALMO);
        }
    }
}
