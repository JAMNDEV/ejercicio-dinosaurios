package com.jamndev.dinosaurios.springboot.service;

import com.jamndev.dinosaurios.springboot.config.ParqueProperties;
import com.jamndev.dinosaurios.springboot.dto.CrearDinosaurioRequest;
import com.jamndev.dinosaurios.springboot.dto.CrearTuristaRequest;
import com.jamndev.dinosaurios.springboot.enums.TamanoDinosaurio;
import com.jamndev.dinosaurios.springboot.enums.TipoDinosaurio;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

/**
 * Carga inicial del parque al arrancar la aplicacion.
 */
@Component
public class ParqueBootstrapService implements ApplicationRunner {
    private final SimulacionService simulacionService;
    private final ParqueProperties parqueProperties;

    /**
     * Constructor de inicializador.
     *
     * @param simulacionService servicio de negocio principal
     * @param parqueProperties propiedades de inicializacion
     */
    public ParqueBootstrapService(SimulacionService simulacionService, ParqueProperties parqueProperties) {
        this.simulacionService = simulacionService;
        this.parqueProperties = parqueProperties;
    }

    /**
     * Inicializa turistas, dinosaurios y energia al arranque.
     *
     * @param args argumentos de aplicacion
     */
    @Override
    public void run(ApplicationArguments args) {
        SistemaEnergia.getInstance().reiniciar(parqueProperties.getEnergiaInicial());

        if (simulacionService.listarTuristas().isEmpty() && simulacionService.listarDinosaurios().isEmpty()) {
            for (int i = 0; i < parqueProperties.getTuristasIniciales(); i++) {
                simulacionService.registrarTurista(new CrearTuristaRequest("Turista " + (i + 1), 1000 + i * 20));
            }
            for (int i = 0; i < parqueProperties.getDinosauriosCarnivoros(); i++) {
                simulacionService.registrarDinosaurio(new CrearDinosaurioRequest(
                        null,
                        TipoDinosaurio.CARNIVORO,
                        TamanoDinosaurio.MEDIANO
                ));
            }
            for (int i = 0; i < parqueProperties.getDinosauriosHerbivoros(); i++) {
                simulacionService.registrarDinosaurio(new CrearDinosaurioRequest(
                        null,
                        TipoDinosaurio.HERBIVORO,
                        TamanoDinosaurio.GRANDE
                ));
            }
        }
    }
}
