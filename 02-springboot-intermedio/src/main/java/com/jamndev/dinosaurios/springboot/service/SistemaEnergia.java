package com.jamndev.dinosaurios.springboot.service;

/**
 * Singleton para administrar energia del parque.
 */
public final class SistemaEnergia {
    private static final SistemaEnergia INSTANCE = new SistemaEnergia();

    private int nivel = 100;

    private SistemaEnergia() {
    }

    /**
     * Obtiene la instancia unica del sistema.
     *
     * @return singleton de energia
     */
    public static SistemaEnergia getInstance() {
        return INSTANCE;
    }

    /**
     * Reinicia el nivel de energia.
     *
     * @param nivelInicial nivel inicial en porcentaje
     */
    public synchronized void reiniciar(int nivelInicial) {
        this.nivel = clamp(nivelInicial);
    }

    /**
     * Consume energia del sistema.
     *
     * @param cantidad cantidad a descontar
     */
    public synchronized void consumir(int cantidad) {
        this.nivel = clamp(this.nivel - cantidad);
    }

    /**
     * Recupera energia del sistema.
     *
     * @param cantidad cantidad a recuperar
     */
    public synchronized void recuperar(int cantidad) {
        this.nivel = clamp(this.nivel + cantidad);
    }

    /**
     * Nivel actual de energia.
     *
     * @return porcentaje de energia
     */
    public synchronized int getNivel() {
        return nivel;
    }

    private int clamp(int valor) {
        return Math.max(0, Math.min(100, valor));
    }
}
