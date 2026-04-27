package com.jamndev.dinosaurios.consola.simulacion;

import com.jamndev.dinosaurios.consola.config.ConfiguracionParque;
import com.jamndev.dinosaurios.consola.enums.TipoDinosaurio;
import com.jamndev.dinosaurios.consola.service.ParqueService;
import com.jamndev.dinosaurios.consola.util.EntradaConsola;

import java.nio.file.Path;

/**
 * Punto de entrada para la version de consola del ejercicio.
 */
public class AppConsola {

    /**
     * Ejecuta menu manual y opciones de simulacion automatica.
     *
     * @param args opcionalmente ruta al archivo properties
     */
    public static void main(String[] args) {
        Path rutaConfig = args.length > 0
                ? Path.of(args[0])
                : Path.of("config/parque.properties");

        ConfiguracionParque configuracion = ConfiguracionParque.cargar(rutaConfig);
        ParqueService parqueService = new ParqueService(configuracion);
        EntradaConsola entrada = new EntradaConsola();

        parqueService.inicializar();
        System.out.println("Simulacion iniciada con Java consola.");

        boolean continuar = true;
        while (continuar) {
            mostrarMenu();
            int opcion = entrada.leerEntero("Selecciona opcion: ", 0, 7);

            switch (opcion) {
                case 1 -> {
                    String nombre = entrada.leerTexto("Nombre del turista: ");
                    double dinero = entrada.leerDecimal("Dinero inicial: ");
                    parqueService.registrarTurista(nombre, dinero);
                    System.out.println("Turista registrado.");
                }
                case 2 -> {
                    int tipo = entrada.leerEntero("Tipo (1=Carnivoro, 2=Herbivoro): ", 1, 2);
                    parqueService.crearDinosaurio(tipo == 1 ? TipoDinosaurio.CARNIVORO : TipoDinosaurio.HERBIVORO);
                    System.out.println("Dinosaurio registrado.");
                }
                case 3 -> {
                    parqueService.ejecutarCiclo();
                    parqueService.imprimirUltimosEventos(10);
                }
                case 4 -> {
                    int ciclos = entrada.leerEntero("Cantidad de ciclos automaticos: ", 1, 50);
                    for (int i = 0; i < ciclos; i++) {
                        parqueService.ejecutarCiclo();
                    }
                    parqueService.imprimirUltimosEventos(20);
                }
                case 5 -> parqueService.imprimirResumen();
                case 6 -> parqueService.imprimirUltimosEventos(25);
                case 7 -> imprimirAyuda();
                case 0 -> continuar = false;
                default -> System.out.println("Opcion no soportada");
            }
        }

        System.out.println("Fin de simulacion.");
    }

    private static void mostrarMenu() {
        System.out.println("\n=== MENU PARQUE DINOSAURIOS (BASICO) ===");
        System.out.println("1) Registrar turista");
        System.out.println("2) Registrar dinosaurio");
        System.out.println("3) Ejecutar un ciclo (manual)");
        System.out.println("4) Ejecutar N ciclos (automatico)");
        System.out.println("5) Mostrar resumen");
        System.out.println("6) Mostrar bitacora reciente");
        System.out.println("7) Ayuda");
        System.out.println("0) Salir");
    }

    private static void imprimirAyuda() {
        System.out.println("\nEste ejercicio permite operar en modo manual o automatico.");
        System.out.println("- Manual: ejecuta un ciclo cada vez (opcion 3).");
        System.out.println("- Automatico: ejecuta varios ciclos seguidos (opcion 4).");
        System.out.println("La simulacion imprime secuencia y resumen para seguimiento.");
    }
}
