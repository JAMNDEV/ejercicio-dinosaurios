package com.jamndev.dinosaurios.consola.config;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * Encapsula la carga de configuracion externa para la simulacion.
 */
public class ConfiguracionParque {
    private final int turistasIniciales;
    private final int carnivorosIniciales;
    private final int herbivorosIniciales;
    private final int capacidadMaxima;
    private final int energiaInicial;

    private ConfiguracionParque(int turistasIniciales,
                                int carnivorosIniciales,
                                int herbivorosIniciales,
                                int capacidadMaxima,
                                int energiaInicial) {
        this.turistasIniciales = turistasIniciales;
        this.carnivorosIniciales = carnivorosIniciales;
        this.herbivorosIniciales = herbivorosIniciales;
        this.capacidadMaxima = capacidadMaxima;
        this.energiaInicial = energiaInicial;
    }

    /**
     * Carga configuracion desde una ruta del filesystem.
     *
     * @param ruta ruta al archivo `.properties`
     * @return configuracion del parque
     */
    public static ConfiguracionParque cargar(Path ruta) {
        Properties properties = new Properties();
        try (InputStream inputStream = Files.newInputStream(ruta)) {
            properties.load(inputStream);
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo leer configuracion en: " + ruta, e);
        }

        int turistas = entero(properties, "tourists", 10);
        int carnivoros = entero(properties, "dinosaurs.carnivores", 3);
        int herbivoros = entero(properties, "dinosaurs.herbivores", 5);
        int capacidad = entero(properties, "max_capacity", 100);
        int energia = entero(properties, "energy_capacity", 100);

        return new ConfiguracionParque(turistas, carnivoros, herbivoros, capacidad, energia);
    }

    private static int entero(Properties properties, String clave, int valorDefecto) {
        String valor = properties.getProperty(clave);
        if (valor == null || valor.isBlank()) {
            return valorDefecto;
        }
        try {
            return Integer.parseInt(valor.trim());
        } catch (NumberFormatException ex) {
            return valorDefecto;
        }
    }

    public int getTuristasIniciales() {
        return turistasIniciales;
    }

    public int getCarnivorosIniciales() {
        return carnivorosIniciales;
    }

    public int getHerbivorosIniciales() {
        return herbivorosIniciales;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public int getEnergiaInicial() {
        return energiaInicial;
    }
}
