package com.jamndev.dinosaurios.springboot.service;

import com.jamndev.dinosaurios.springboot.config.ParqueProperties;
import com.jamndev.dinosaurios.springboot.domain.DinosaurioEntity;
import com.jamndev.dinosaurios.springboot.domain.EventoEntity;
import com.jamndev.dinosaurios.springboot.domain.TuristaEntity;
import com.jamndev.dinosaurios.springboot.dto.CrearDinosaurioRequest;
import com.jamndev.dinosaurios.springboot.dto.CrearTuristaRequest;
import com.jamndev.dinosaurios.springboot.dto.ResumenMonitoreoResponse;
import com.jamndev.dinosaurios.springboot.enums.EstadoDinosaurio;
import com.jamndev.dinosaurios.springboot.enums.EstadoTurista;
import com.jamndev.dinosaurios.springboot.enums.TipoDinosaurio;
import com.jamndev.dinosaurios.springboot.enums.TipoEvento;
import com.jamndev.dinosaurios.springboot.repository.DinosaurioRepository;
import com.jamndev.dinosaurios.springboot.repository.TuristaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Random;

/**
 * Servicio principal de negocio para operaciones del parque.
 */
@Service
@Transactional
public class SimulacionService {
    private static final String[] ZONAS = {
            "ARRIBO", "RECINTO_CENTRAL", "BANOS", "OBSERVACION_A", "OBSERVACION_B"
    };

    private final TuristaRepository turistaRepository;
    private final DinosaurioRepository dinosaurioRepository;
    private final DinosaurioFactoryService dinosaurioFactoryService;
    private final CodigoService codigoService;
    private final RegistroEventosService registroEventosService;
    private final ParqueProperties parqueProperties;
    private final Random random;

    /**
     * Constructor principal del servicio.
     *
     * @param turistaRepository repositorio de turistas
     * @param dinosaurioRepository repositorio de dinosaurios
     * @param dinosaurioFactoryService fabrica de dinosaurios
     * @param codigoService generador de codigos
     * @param registroEventosService servicio de bitacora
     * @param parqueProperties propiedades externas
     */
    public SimulacionService(TuristaRepository turistaRepository,
                             DinosaurioRepository dinosaurioRepository,
                             DinosaurioFactoryService dinosaurioFactoryService,
                             CodigoService codigoService,
                             RegistroEventosService registroEventosService,
                             ParqueProperties parqueProperties) {
        this.turistaRepository = turistaRepository;
        this.dinosaurioRepository = dinosaurioRepository;
        this.dinosaurioFactoryService = dinosaurioFactoryService;
        this.codigoService = codigoService;
        this.registroEventosService = registroEventosService;
        this.parqueProperties = parqueProperties;
        this.random = new Random();
    }

    /**
     * Registra un turista en base de datos.
     *
     * @param request datos del turista
     * @return turista persistido
     */
    public TuristaEntity registrarTurista(CrearTuristaRequest request) {
        long totalTuristas = turistaRepository.count();
        if (totalTuristas >= parqueProperties.getCapacidadMaxima()) {
            throw new IllegalStateException("Capacidad maxima de turistas alcanzada");
        }

        TuristaEntity turista = new TuristaEntity();
        turista.setCodigo(codigoService.siguienteTurista());
        turista.setNombre(request.nombre());
        turista.setDinero(request.dinero());
        turista.setUbicacionActual("ARRIBO");
        turista.setEstado(EstadoTurista.ACTIVO);

        TuristaEntity guardado = turistaRepository.save(turista);
        registroEventosService.registrar(TipoEvento.LLEGADA_TURISTA,
                "Llego " + guardado.getCodigo() + " " + guardado.getNombre());
        return guardado;
    }

    /**
     * Registra un dinosaurio en base de datos.
     *
     * @param request datos del dinosaurio
     * @return dinosaurio persistido
     */
    public DinosaurioEntity registrarDinosaurio(CrearDinosaurioRequest request) {
        String codigo = codigoService.siguienteDinosaurio();
        String nombre = request.nombre();
        if (nombre == null || nombre.isBlank()) {
            nombre = request.tipo() == TipoDinosaurio.CARNIVORO ? "Raptor-" + codigo : "Trike-" + codigo;
        }

        DinosaurioEntity entity = dinosaurioFactoryService.crear(codigo, nombre, request.tipo(), request.tamano());
        return dinosaurioRepository.save(entity);
    }

    /**
     * Ejecuta N ciclos de simulacion del parque.
     *
     * @param cantidad cantidad de ciclos
     * @return resumen posterior a ejecucion
     */
    public ResumenMonitoreoResponse ejecutarCiclos(int cantidad) {
        int ciclos = Math.max(1, cantidad);
        for (int i = 0; i < ciclos; i++) {
            ejecutarCiclo();
        }
        return resumenMonitoreo();
    }

    /**
     * Lista turistas actuales.
     *
     * @return lista de turistas
     */
    @Transactional(readOnly = true)
    public List<TuristaEntity> listarTuristas() {
        return turistaRepository.findAll();
    }

    /**
     * Lista dinosaurios actuales.
     *
     * @return lista de dinosaurios
     */
    @Transactional(readOnly = true)
    public List<DinosaurioEntity> listarDinosaurios() {
        return dinosaurioRepository.findAll();
    }

    /**
     * Lista ultimos eventos registrados.
     *
     * @param limite limite de eventos
     * @return lista de eventos
     */
    @Transactional(readOnly = true)
    public List<EventoEntity> listarUltimosEventos(int limite) {
        return registroEventosService.ultimos(limite);
    }

    /**
     * Calcula resumen actual para monitoreo.
     *
     * @return resumen agregado
     */
    @Transactional(readOnly = true)
    public ResumenMonitoreoResponse resumenMonitoreo() {
        List<DinosaurioEntity> dinosaurios = dinosaurioRepository.findAll();
        long agresivos = dinosaurios.stream().filter(d -> d.getEstado() == EstadoDinosaurio.AGRESIVO).count();
        long escapados = dinosaurios.stream().filter(d -> d.getEstado() == EstadoDinosaurio.ESCAPADO).count();

        return new ResumenMonitoreoResponse(
                turistaRepository.count(),
                dinosaurios.size(),
                agresivos,
                escapados,
                SistemaEnergia.getInstance().getNivel(),
                registroEventosService.totalEventos()
        );
    }

    private void ejecutarCiclo() {
        moverTuristas();
        actualizarDinosaurios();
        evaluarEventosCriticos();

        ResumenMonitoreoResponse resumen = resumenMonitoreo();
        registroEventosService.registrar(TipoEvento.RESUMEN,
                "turistas=" + resumen.turistasActivos() +
                        ", dinosaurios=" + resumen.dinosauriosTotales() +
                        ", energia=" + resumen.energiaDisponible() + "%" +
                        ", agresivos=" + resumen.dinosauriosAgresivos() +
                        ", escapados=" + resumen.dinosauriosEscapados());
    }

    private void moverTuristas() {
        List<TuristaEntity> turistas = turistaRepository.findAll();
        for (TuristaEntity turista : turistas) {
            if (turista.getEstado() == EstadoTurista.SALIO) {
                continue;
            }
            String zona = ZONAS[random.nextInt(ZONAS.length)];
            turista.setUbicacionActual(zona);
            turista.setEstado("BANOS".equals(zona) && random.nextBoolean()
                    ? EstadoTurista.DESCANSANDO
                    : EstadoTurista.ACTIVO);
            registroEventosService.registrar(TipoEvento.RECORRIDO,
                    turista.getCodigo() + " recorre " + zona);
        }
        turistaRepository.saveAll(turistas);
    }

    private void actualizarDinosaurios() {
        List<DinosaurioEntity> dinosaurios = dinosaurioRepository.findAll();
        for (DinosaurioEntity dinosaurio : dinosaurios) {
            dinosaurio.setHambre(clamp(dinosaurio.getHambre() + random.nextInt(18)));
            dinosaurio.setAgresividad(clamp(dinosaurio.getAgresividad() + random.nextInt(20)));
            if (dinosaurio.getAgresividad() > 70 || dinosaurio.getHambre() > 75) {
                dinosaurio.setEstado(EstadoDinosaurio.AGRESIVO);
                registroEventosService.registrar(TipoEvento.DINO_AGRESIVO,
                        dinosaurio.getCodigo() + " esta agresivo");
            } else if (dinosaurio.getEstado() != EstadoDinosaurio.ESCAPADO) {
                dinosaurio.setEstado(EstadoDinosaurio.CALMO);
            }
        }
        dinosaurioRepository.saveAll(dinosaurios);
    }

    private void evaluarEventosCriticos() {
        if (random.nextInt(100) < 20) {
            int consumo = 5 + random.nextInt(15);
            SistemaEnergia.getInstance().consumir(consumo);
            registroEventosService.registrar(TipoEvento.FALLA_ENERGIA,
                    "Falla de energia, nivel=" + SistemaEnergia.getInstance().getNivel() + "%");
        }

        List<DinosaurioEntity> dinosaurios = dinosaurioRepository.findAll();
        if (!dinosaurios.isEmpty() && random.nextInt(100) < 10) {
            DinosaurioEntity dino = dinosaurios.get(random.nextInt(dinosaurios.size()));
            dino.setEstado(EstadoDinosaurio.ESCAPADO);
            dinosaurioRepository.save(dino);
            registroEventosService.registrar(TipoEvento.ESCAPE_DINO, "Escape de " + dino.getCodigo());

            List<TuristaEntity> turistas = turistaRepository.findAll();
            for (TuristaEntity turista : turistas) {
                if (random.nextBoolean()) {
                    turista.setEstado(EstadoTurista.EN_PELIGRO);
                }
            }
            turistaRepository.saveAll(turistas);
        }

        SistemaEnergia.getInstance().recuperar(2);
    }

    private int clamp(int valor) {
        return Math.max(0, Math.min(100, valor));
    }
}
