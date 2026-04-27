package com.jamndev.dinosaurios.springboot.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Propiedades externas de la simulacion del parque.
 */
@ConfigurationProperties(prefix = "parque")
public class ParqueProperties {
    private int turistasIniciales = 20;
    private int dinosauriosCarnivoros = 5;
    private int dinosauriosHerbivoros = 7;
    private int capacidadMaxima = 150;
    private int energiaInicial = 100;

    public int getTuristasIniciales() {
        return turistasIniciales;
    }

    public void setTuristasIniciales(int turistasIniciales) {
        this.turistasIniciales = turistasIniciales;
    }

    public int getDinosauriosCarnivoros() {
        return dinosauriosCarnivoros;
    }

    public void setDinosauriosCarnivoros(int dinosauriosCarnivoros) {
        this.dinosauriosCarnivoros = dinosauriosCarnivoros;
    }

    public int getDinosauriosHerbivoros() {
        return dinosauriosHerbivoros;
    }

    public void setDinosauriosHerbivoros(int dinosauriosHerbivoros) {
        this.dinosauriosHerbivoros = dinosauriosHerbivoros;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    public int getEnergiaInicial() {
        return energiaInicial;
    }

    public void setEnergiaInicial(int energiaInicial) {
        this.energiaInicial = energiaInicial;
    }
}
