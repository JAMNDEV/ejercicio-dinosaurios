package com.jamndev.dinosaurios.springboot.service;

import com.jamndev.dinosaurios.springboot.domain.DinosaurioEntity;
import com.jamndev.dinosaurios.springboot.enums.EstadoDinosaurio;
import com.jamndev.dinosaurios.springboot.enums.TamanoDinosaurio;
import com.jamndev.dinosaurios.springboot.enums.TipoDinosaurio;
import org.springframework.stereotype.Service;

/**
 * Fabrica para construir dinosaurios con reglas por tipo.
 */
@Service
public class DinosaurioFactoryService {

    /**
     * Crea un dinosaurio segun tipo y tamaño.
     *
     * @param codigo codigo de negocio
     * @param nombre nombre amigable
     * @param tipo tipo principal
     * @param tamano tamaño del dinosaurio
     * @return entidad lista para persistencia
     */
    public DinosaurioEntity crear(String codigo, String nombre, TipoDinosaurio tipo, TamanoDinosaurio tamano) {
        DinosaurioEntity entity = new DinosaurioEntity();
        entity.setCodigo(codigo);
        entity.setNombre(nombre);
        entity.setTipo(tipo);
        entity.setTamano(tamano == null ? TamanoDinosaurio.MEDIANO : tamano);
        entity.setEstado(EstadoDinosaurio.CALMO);
        entity.setHambre(20);
        entity.setAgresividad(tipo == TipoDinosaurio.CARNIVORO ? 35 : 15);
        return entity;
    }
}
