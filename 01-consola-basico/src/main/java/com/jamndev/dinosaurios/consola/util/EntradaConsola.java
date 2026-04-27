package com.jamndev.dinosaurios.consola.util;

import java.util.Scanner;

/**
 * Utilidad para lecturas simples y validadas en consola.
 */
public class EntradaConsola {
    private final Scanner scanner;

    /**
     * Crea un lector de consola basado en scanner.
     */
    public EntradaConsola() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Lee un entero con validacion de rango.
     *
     * @param mensaje texto mostrado al usuario
     * @param min valor minimo
     * @param max valor maximo
     * @return entero validado
     */
    public int leerEntero(String mensaje, int min, int max) {
        while (true) {
            System.out.print(mensaje);
            String linea = scanner.nextLine();
            try {
                int valor = Integer.parseInt(linea.trim());
                if (valor >= min && valor <= max) {
                    return valor;
                }
            } catch (NumberFormatException ignored) {
                // ciclo continua para reintentar
            }
            System.out.println("Valor invalido. Ingresa un numero entre " + min + " y " + max + ".");
        }
    }

    /**
     * Lee una cadena no vacia.
     *
     * @param mensaje texto mostrado al usuario
     * @return texto capturado
     */
    public String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String valor = scanner.nextLine();
            if (!valor.isBlank()) {
                return valor.trim();
            }
            System.out.println("El texto no puede estar vacio.");
        }
    }

    /**
     * Lee un valor decimal positivo.
     *
     * @param mensaje texto mostrado al usuario
     * @return decimal capturado
     */
    public double leerDecimal(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = scanner.nextLine();
            try {
                double valor = Double.parseDouble(linea.trim());
                if (valor >= 0) {
                    return valor;
                }
            } catch (NumberFormatException ignored) {
                // ciclo continua para reintentar
            }
            System.out.println("Valor invalido. Ingresa un numero decimal positivo.");
        }
    }
}
