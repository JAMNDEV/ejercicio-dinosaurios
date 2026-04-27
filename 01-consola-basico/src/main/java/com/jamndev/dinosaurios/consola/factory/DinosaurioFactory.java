package com.jamndev.dinosaurios.consola.factory;

import com.jamndev.dinosaurios.consola.domain.Carnivoro;
import com.jamndev.dinosaurios.consola.domain.Dinosaurio;
import com.jamndev.dinosaurios.consola.domain.Herbivoro;
import com.jamndev.dinosaurios.consola.enums.TamanoDinosaurio;
import com.jamndev.dinosaurios.consola.enums.TipoDinosaurio;

/**
 * Fabrica para crear dinosaurios por tipo.
 */
public class DinosaurioFactory {

    /**
     * Crea un dinosaurio concreto segun su tipo.
     *
     * @param id id del dinosaurio
     * @param nombre nombre del dinosaurio
     * @param tipo tipo principal
     * @param tamano tamaño del dinosaurio
     * @return instancia de dinosaurio concreta
     */
    public Dinosaurio crear(String id, String nombre, TipoDinosaurio tipo, TamanoDinosaurio tamano) {
        if (tipo == TipoDinosaurio.CARNIVORO) {
            return new Carnivoro(id, nombre, tamano);
        }
        return new Herbivoro(id, nombre, tamano);
    }
}
