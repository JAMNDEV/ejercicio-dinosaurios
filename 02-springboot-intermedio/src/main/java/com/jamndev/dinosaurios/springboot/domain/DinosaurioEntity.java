package com.jamndev.dinosaurios.springboot.domain;

import com.jamndev.dinosaurios.springboot.enums.EstadoDinosaurio;
import com.jamndev.dinosaurios.springboot.enums.TamanoDinosaurio;
import com.jamndev.dinosaurios.springboot.enums.TipoDinosaurio;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidad persistente para dinosaurios del parque.
 */
@Entity
@Table(name = "dinosaurios")
public class DinosaurioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 20)
    private String codigo;

    @Column(nullable = false, length = 80)
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoDinosaurio tipo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TamanoDinosaurio tamano;

    @Column(nullable = false)
    private int hambre;

    @Column(nullable = false)
    private int agresividad;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoDinosaurio estado;

    public Long getId() {
        return id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public TipoDinosaurio getTipo() {
        return tipo;
    }

    public void setTipo(TipoDinosaurio tipo) {
        this.tipo = tipo;
    }

    public TamanoDinosaurio getTamano() {
        return tamano;
    }

    public void setTamano(TamanoDinosaurio tamano) {
        this.tamano = tamano;
    }

    public int getHambre() {
        return hambre;
    }

    public void setHambre(int hambre) {
        this.hambre = hambre;
    }

    public int getAgresividad() {
        return agresividad;
    }

    public void setAgresividad(int agresividad) {
        this.agresividad = agresividad;
    }

    public EstadoDinosaurio getEstado() {
        return estado;
    }

    public void setEstado(EstadoDinosaurio estado) {
        this.estado = estado;
    }
}
