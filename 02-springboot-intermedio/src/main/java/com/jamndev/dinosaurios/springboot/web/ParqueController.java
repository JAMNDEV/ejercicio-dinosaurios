package com.jamndev.dinosaurios.springboot.web;

import com.jamndev.dinosaurios.springboot.domain.DinosaurioEntity;
import com.jamndev.dinosaurios.springboot.domain.EventoEntity;
import com.jamndev.dinosaurios.springboot.domain.TuristaEntity;
import com.jamndev.dinosaurios.springboot.dto.CrearDinosaurioRequest;
import com.jamndev.dinosaurios.springboot.dto.CrearTuristaRequest;
import com.jamndev.dinosaurios.springboot.dto.ResumenMonitoreoResponse;
import com.jamndev.dinosaurios.springboot.service.SimulacionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * API REST para administrar y simular el parque.
 */
@RestController
@RequestMapping("/api")
public class ParqueController {
    private final SimulacionService simulacionService;

    /**
     * Constructor del controlador.
     *
     * @param simulacionService servicio de simulacion
     */
    public ParqueController(SimulacionService simulacionService) {
        this.simulacionService = simulacionService;
    }

    /**
     * Crea un turista.
     *
     * @param request request validado
     * @return turista persistido
     */
    @PostMapping("/turistas")
    public TuristaEntity crearTurista(@Valid @RequestBody CrearTuristaRequest request) {
        return simulacionService.registrarTurista(request);
    }

    /**
     * Lista turistas.
     *
     * @return lista de turistas
     */
    @GetMapping("/turistas")
    public List<TuristaEntity> listarTuristas() {
        return simulacionService.listarTuristas();
    }

    /**
     * Crea un dinosaurio.
     *
     * @param request request validado
     * @return dinosaurio persistido
     */
    @PostMapping("/dinosaurios")
    public DinosaurioEntity crearDinosaurio(@Valid @RequestBody CrearDinosaurioRequest request) {
        return simulacionService.registrarDinosaurio(request);
    }

    /**
     * Lista dinosaurios.
     *
     * @return lista de dinosaurios
     */
    @GetMapping("/dinosaurios")
    public List<DinosaurioEntity> listarDinosaurios() {
        return simulacionService.listarDinosaurios();
    }

    /**
     * Ejecuta ciclos de simulacion.
     *
     * @param cantidad cantidad de ciclos
     * @return resumen actualizado
     */
    @PostMapping("/simulacion/ciclos")
    public ResumenMonitoreoResponse ejecutarCiclos(@RequestParam(defaultValue = "1") int cantidad) {
        return simulacionService.ejecutarCiclos(cantidad);
    }

    /**
     * Obtiene resumen de monitoreo.
     *
     * @return resumen actual
     */
    @GetMapping("/monitoreo/resumen")
    public ResumenMonitoreoResponse resumen() {
        return simulacionService.resumenMonitoreo();
    }

    /**
     * Lista ultimos eventos.
     *
     * @param limit maximo de eventos
     * @return lista de eventos
     */
    @GetMapping("/eventos")
    public List<EventoEntity> eventos(@RequestParam(defaultValue = "20") int limit) {
        return simulacionService.listarUltimosEventos(limit);
    }
}
