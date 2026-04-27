package com.jamndev.dinosaurios.consola.service;

import com.jamndev.dinosaurios.consola.config.ConfiguracionParque;
import com.jamndev.dinosaurios.consola.domain.Dinosaurio;
import com.jamndev.dinosaurios.consola.domain.EventoSistema;
import com.jamndev.dinosaurios.consola.domain.Turista;
import com.jamndev.dinosaurios.consola.enums.EstadoDinosaurio;
import com.jamndev.dinosaurios.consola.enums.EstadoTurista;
import com.jamndev.dinosaurios.consola.enums.TamanoDinosaurio;
import com.jamndev.dinosaurios.consola.enums.TipoDinosaurio;
import com.jamndev.dinosaurios.consola.enums.TipoEvento;
import com.jamndev.dinosaurios.consola.factory.DinosaurioFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Servicio principal de negocio para operar el parque.
 */
public class ParqueService {
    private static final String[] ZONAS = {
            "ARRIBO", "RECINTO_CENTRAL", "BANOS", "OBSERVACION_A", "OBSERVACION_B"
    };

    private final ConfiguracionParque configuracion;
    private final List<Turista> turistas;
    private final List<Dinosaurio> dinosaurios;
    private final DinosaurioFactory dinosaurioFactory;
    private final BitacoraEventos bitacora;
    private final Random random;

    private int energiaDisponible;
    private int secuenciaTurista = 1;
    private int secuenciaDino = 1;

    /**
     * Construye el servicio con la configuracion recibida.
     *
     * @param configuracion parametros externos del parque
     */
    public ParqueService(ConfiguracionParque configuracion) {
        this.configuracion = configuracion;
        this.turistas = new ArrayList<>();
        this.dinosaurios = new ArrayList<>();
        this.dinosaurioFactory = new DinosaurioFactory();
        this.bitacora = BitacoraEventos.getInstance();
        this.random = new Random();
        this.energiaDisponible = configuracion.getEnergiaInicial();
    }

    /**
     * Inicializa la simulacion con datos base de configuracion.
     */
    public void inicializar() {
        bitacora.limpiar();
        for (int i = 0; i < configuracion.getTuristasIniciales(); i++) {
            registrarTurista("Turista " + (i + 1), 1000 + random.nextInt(1000));
        }
        for (int i = 0; i < configuracion.getCarnivorosIniciales(); i++) {
            crearDinosaurio(TipoDinosaurio.CARNIVORO);
        }
        for (int i = 0; i < configuracion.getHerbivorosIniciales(); i++) {
            crearDinosaurio(TipoDinosaurio.HERBIVORO);
        }
        bitacora.registrar(new EventoSistema(TipoEvento.RESUMEN, "Simulacion inicializada"));
    }

    /**
     * Registra un nuevo turista si hay cupo.
     *
     * @param nombre nombre del turista
     * @param dinero dinero de entrada
     * @return turista creado
     */
    public Turista registrarTurista(String nombre, double dinero) {
        if (turistas.size() >= configuracion.getCapacidadMaxima()) {
            throw new IllegalStateException("Capacidad maxima alcanzada");
        }
        Turista turista = new Turista(String.format("T-%03d", secuenciaTurista++), nombre, dinero);
        turistas.add(turista);
        bitacora.registrar(new EventoSistema(TipoEvento.LLEGADA_TURISTA,
                "Llega " + turista.getId() + " " + turista.getNombre()));
        return turista;
    }

    /**
     * Crea un dinosaurio por tipo con nombre e ID automaticos.
     *
     * @param tipo tipo biologico deseado
     * @return dinosaurio creado
     */
    public Dinosaurio crearDinosaurio(TipoDinosaurio tipo) {
        TamanoDinosaurio[] tamanos = TamanoDinosaurio.values();
        TamanoDinosaurio tamano = tamanos[random.nextInt(tamanos.length)];
        String id = String.format("D-%03d", secuenciaDino++);
        String nombre = tipo == TipoDinosaurio.CARNIVORO ? "Raptor-" + id : "Trike-" + id;
        Dinosaurio dinosaurio = dinosaurioFactory.crear(id, nombre, tipo, tamano);
        dinosaurios.add(dinosaurio);
        return dinosaurio;
    }

    /**
     * Ejecuta un ciclo completo de simulacion e imprime la secuencia en consola.
     */
    public void ejecutarCiclo() {
        moverTuristas();
        actualizarDinosaurios();
        evaluarEventosCriticos();
        imprimirResumen();
    }

    private void moverTuristas() {
        for (Turista turista : turistas) {
            if (turista.getEstado() == EstadoTurista.SALIO) {
                continue;
            }
            String zona = ZONAS[random.nextInt(ZONAS.length)];
            turista.setUbicacionActual(zona);
            if ("BANOS".equals(zona) && random.nextBoolean()) {
                turista.setEstado(EstadoTurista.DESCANSANDO);
            } else {
                turista.setEstado(EstadoTurista.ACTIVO);
            }
            bitacora.registrar(new EventoSistema(TipoEvento.RECORRIDO,
                    turista.getId() + " en " + turista.getUbicacionActual()));
        }
    }

    private void actualizarDinosaurios() {
        for (Dinosaurio dinosaurio : dinosaurios) {
            dinosaurio.actualizarComportamiento(random);
            if (dinosaurio.getEstado() == EstadoDinosaurio.AGRESIVO) {
                bitacora.registrar(new EventoSistema(TipoEvento.DINO_AGRESIVO,
                        dinosaurio.getId() + " ahora agresivo"));
            }
        }
    }

    private void evaluarEventosCriticos() {
        if (random.nextInt(100) < 20) {
            energiaDisponible = Math.max(0, energiaDisponible - (5 + random.nextInt(15)));
            bitacora.registrar(new EventoSistema(TipoEvento.FALLA_ENERGIA,
                    "Falla de energia, nivel actual " + energiaDisponible + "%"));
        }

        if (!dinosaurios.isEmpty() && random.nextInt(100) < 12) {
            Dinosaurio dinosaurio = dinosaurios.get(random.nextInt(dinosaurios.size()));
            dinosaurio.setEstado(EstadoDinosaurio.ESCAPADO);
            bitacora.registrar(new EventoSistema(TipoEvento.ESCAPE_DINO,
                    "Escape detectado: " + dinosaurio.getId()));
            for (Turista turista : turistas) {
                if (random.nextBoolean()) {
                    turista.setEstado(EstadoTurista.EN_PELIGRO);
                }
            }
        }

        energiaDisponible = Math.max(0, Math.min(100, energiaDisponible + 2));
    }

    /**
     * Imprime un resumen de monitoreo del estado actual.
     */
    public void imprimirResumen() {
        long agresivos = dinosaurios.stream().filter(d -> d.getEstado() == EstadoDinosaurio.AGRESIVO).count();
        long escapados = dinosaurios.stream().filter(d -> d.getEstado() == EstadoDinosaurio.ESCAPADO).count();
        long enPeligro = turistas.stream().filter(t -> t.getEstado() == EstadoTurista.EN_PELIGRO).count();

        EventoSistema resumen = new EventoSistema(TipoEvento.RESUMEN,
                "turistas=" + turistas.size() +
                        ", dinosaurios=" + dinosaurios.size() +
                        ", energia=" + energiaDisponible + "%" +
                        ", dino_agresivos=" + agresivos +
                        ", dino_escapados=" + escapados +
                        ", turistas_en_peligro=" + enPeligro);
        bitacora.registrar(resumen);
        System.out.println(resumen.formatear());
    }

    /**
     * Imprime los ultimos eventos registrados en bitacora.
     *
     * @param cantidad cantidad maxima a mostrar
     */
    public void imprimirUltimosEventos(int cantidad) {
        List<EventoSistema> eventos = bitacora.listar();
        int inicio = Math.max(0, eventos.size() - cantidad);
        for (int i = inicio; i < eventos.size(); i++) {
            System.out.println(eventos.get(i).formatear());
        }
    }

    public int getTuristasActivos() {
        return turistas.size();
    }

    public int getDinosauriosActivos() {
        return dinosaurios.size();
    }

    public int getEnergiaDisponible() {
        return energiaDisponible;
    }
}
