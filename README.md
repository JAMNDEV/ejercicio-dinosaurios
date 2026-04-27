# Ejercicio Dinosaurios

Repositorio con dos versiones completas del laboratorio de dinosaurios:

1. `01-consola-basico`: Java 17 puro en consola (nivel basico).
2. `02-springboot-intermedio`: Spring Boot + H2 (nivel intermedio).

## Objetivo didactico

Aplicar Java 17 en un caso practico de simulacion de parque turistico de dinosaurios, cubriendo modelado de dominio, flujo de eventos, configuracion externa, documentacion con Javadoc, diagramacion y pruebas.

## Entregables incluidos

1. Codigo funcional en ambos ejercicios.
2. Configuracion externa (`.properties` o `application.yml`).
3. README por ejercicio con instrucciones.
4. Diagramas UML de secuencia y flujo (Mermaid).
5. Explicacion de patrones de diseno (minimo 2 por ejercicio).
6. Documentacion Javadoc en el codigo.
7. Pruebas unitarias simples (obligatorias en Spring Boot).
8. Base de datos H2 en el ejercicio Spring Boot.

## Evidencia Javadoc

1. Consola: ejecutar `01-consola-basico` con `javadoc -d docs/javadoc -sourcepath src/main/java -subpackages com.jamndev.dinosaurios.consola`.
2. Spring Boot: ejecutar `02-springboot-intermedio` con `./mvnw javadoc:javadoc`.

## Requisitos tecnicos

1. Java 17 o superior instalado.
2. Para Spring Boot: usar `./mvnw` (incluido en el proyecto).

## Como revisar rapido

1. Abrir [01-consola-basico/README.md](/Users/jamnd/Documents/Playground/ejercicio-dinosaurios/01-consola-basico/README.md).
2. Abrir [02-springboot-intermedio/README.md](/Users/jamnd/Documents/Playground/ejercicio-dinosaurios/02-springboot-intermedio/README.md).
3. Ver diagramas en cada carpeta `docs/diagramas`.
4. Revisar Javadocs en el codigo fuente.

## Nota de niveles

1. Consola: enfoque en fundamentos (POO, menu, validaciones, flujo).
2. Spring Boot: enfoque intermedio (capas, persistencia, REST, pruebas).
