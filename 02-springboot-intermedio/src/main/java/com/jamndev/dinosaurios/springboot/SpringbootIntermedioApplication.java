package com.jamndev.dinosaurios.springboot;

import com.jamndev.dinosaurios.springboot.config.ParqueProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

/**
 * Punto de entrada de la aplicacion Spring Boot intermedia.
 */
@SpringBootApplication
@EnableConfigurationProperties(ParqueProperties.class)
public class SpringbootIntermedioApplication {

    /**
     * Arranca la aplicacion.
     *
     * @param args argumentos de arranque
     */
    public static void main(String[] args) {
        SpringApplication.run(SpringbootIntermedioApplication.class, args);
    }
}
