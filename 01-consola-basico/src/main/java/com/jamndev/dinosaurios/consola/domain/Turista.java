package com.jamndev.dinosaurios.consola.domain;

import com.jamndev.dinosaurios.consola.enums.EstadoTurista;

/**
 * Entidad basica para modelar un visitante del parque.
 */
public class Turista {
    private final String id;
    private final String nombre;
    private double dinero;
    private String ubicacionActual;
    private EstadoTurista estado;

    /**
     * Crea un turista con estado inicial activo.
     *
     * @param id identificador unico del turista
     * @param nombre nombre publico del turista
     * @param dinero dinero de entrada
     */
    public Turista(String id, String nombre, double dinero) {
        this.id = id;
        this.nombre = nombre;
        this.dinero = dinero;
        this.ubicacionActual = "ARRIBO";
        this.estado = EstadoTurista.ACTIVO;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getDinero() {
        return dinero;
    }

    public void setDinero(double dinero) {
        this.dinero = dinero;
    }

    public String getUbicacionActual() {
        return ubicacionActual;
    }

    public void setUbicacionActual(String ubicacionActual) {
        this.ubicacionActual = ubicacionActual;
    }

    public EstadoTurista getEstado() {
        return estado;
    }

    public void setEstado(EstadoTurista estado) {
        this.estado = estado;
    }
}
