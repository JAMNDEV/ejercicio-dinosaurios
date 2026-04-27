# 01 - Consola Basico (Java 17)

Ejercicio orientado a nivel basico para practicar POO y simulacion secuencial en consola.

## Alcance

1. Registro de turistas y dinosaurios.
2. Recorridos por zonas.
3. Eventos aleatorios (falla de energia, dino agresivo, escape).
4. Monitoreo de resumen en consola.
5. Ejecucion manual o automatica.

## Estructura

```text
01-consola-basico/
├── config/
│   └── parque.properties
├── docs/
│   ├── diagramas/
│   │   ├── flujo.md
│   │   └── secuencia.md
│   └── patrones/
│       └── patrones.md
├── scripts/
│   └── run.sh
└── src/main/java/com/jamndev/dinosaurios/consola/
```

## Ejecucion

Desde esta carpeta:

```bash
./scripts/run.sh
```

## Configuracion externa

Archivo: `config/parque.properties`

Claves principales:

1. `tourists`
2. `dinosaurs.carnivores`
3. `dinosaurs.herbivores`
4. `max_capacity`
5. `energy_capacity`

## Entregables cubiertos

1. Codigo funcional.
2. Configuracion externa.
3. README explicativo.
4. UML de secuencia y diagrama de flujo.
5. Explicacion de patrones (2 min).
6. Javadoc en clases principales.

## Generacion de Javadocs

Desde esta carpeta:

```bash
javadoc -d docs/javadoc -sourcepath src/main/java -subpackages com.jamndev.dinosaurios.consola
```

## Nota academica

Este modulo es intencionalmente simple: prioriza claridad y fundamentos antes de frameworks.
