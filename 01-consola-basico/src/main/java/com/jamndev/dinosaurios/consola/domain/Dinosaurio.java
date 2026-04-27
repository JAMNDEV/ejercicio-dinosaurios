package com.jamndev.dinosaurios.consola.domain;

import com.jamndev.dinosaurios.consola.enums.EstadoDinosaurio;
import com.jamndev.dinosaurios.consola.enums.TamanoDinosaurio;
import com.jamndev.dinosaurios.consola.enums.TipoDinosaurio;

import java.util.Random;

/**
 * Clase base para dinosaurios del parque.
 */
public abstract class Dinosaurio {
    private final String id;
    private final String nombre;
    private final TipoDinosaurio tipo;
    private final TamanoDinosaurio tamano;
    private int hambre;
    private int agresividad;
    private EstadoDinosaurio estado;

    /**
     * Constructor base del dinosaurio.
     *
     * @param id identificador del dinosaurio
     * @param nombre nombre visible del dinosaurio
     * @param tipo tipo biologico principal
     * @param tamano tamaño del dinosaurio
     */
    protected Dinosaurio(String id, String nombre, TipoDinosaurio tipo, TamanoDinosaurio tamano) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.tamano = tamano;
        this.hambre = 20;
        this.agresividad = 10;
        this.estado = EstadoDinosaurio.CALMO;
    }

    /**
     * Actualiza hambre y agresividad segun la regla del subtipo.
     *
     * @param random generador pseudoaleatorio de simulacion
     */
    public abstract void actualizarComportamiento(Random random);

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public TipoDinosaurio getTipo() {
        return tipo;
    }

    public TamanoDinosaurio getTamano() {
        return tamano;
    }

    public int getHambre() {
        return hambre;
    }

    public void setHambre(int hambre) {
        this.hambre = clamp(hambre);
    }

    public int getAgresividad() {
        return agresividad;
    }

    public void setAgresividad(int agresividad) {
        this.agresividad = clamp(agresividad);
    }

    public EstadoDinosaurio getEstado() {
        return estado;
    }

    public void setEstado(EstadoDinosaurio estado) {
        this.estado = estado;
    }

    /**
     * Ajusta un valor al rango 0..100.
     *
     * @param valor dato de entrada
     * @return valor validado
     */
    protected int clamp(int valor) {
        return Math.max(0, Math.min(100, valor));
    }
}
