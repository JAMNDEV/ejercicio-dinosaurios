# 02 - Spring Boot Intermedio (Java 17 + H2)

Ejercicio intermedio orientado a arquitectura por capas con persistencia y API REST.

## Objetivos cubiertos

1. Modelado de dominio (turistas, dinosaurios, eventos).
2. Persistencia con Spring Data JPA y H2.
3. Simulacion de eventos dinamicos.
4. Monitoreo por endpoint.
5. Configuracion externa por `application.yml`.
6. Patrones de diseno aplicados.
7. Pruebas unitarias simples.

## Endpoints principales

1. `POST /api/turistas`
2. `GET /api/turistas`
3. `POST /api/dinosaurios`
4. `GET /api/dinosaurios`
5. `POST /api/simulacion/ciclos?cantidad=5`
6. `GET /api/monitoreo/resumen`
7. `GET /api/eventos?limit=20`

## Configuracion externa

Archivo: `src/main/resources/application.yml`

Variables relevantes:

1. `parque.turistas-iniciales`
2. `parque.dinosaurios-carnivoros`
3. `parque.dinosaurios-herbivoros`
4. `parque.capacidad-maxima`
5. `parque.energia-inicial`

## Ejecucion

```bash
./mvnw spring-boot:run
```

## Pruebas

```bash
./mvnw test
```

## Generacion de Javadocs

```bash
./mvnw javadoc:javadoc
```

## H2 Console

Con app en ejecucion:

1. URL: `http://localhost:8080/h2-console`
2. JDBC URL: `jdbc:h2:mem:dinosauriosdb;MODE=LEGACY;DB_CLOSE_DELAY=-1`
3. User: `sa`
4. Password: vacio

## Entregables cubiertos

1. Codigo funcional.
2. Configuracion externa.
3. README explicativo.
4. UML de secuencia y diagrama de flujo.
5. Explicacion de patrones (2 min).
6. Javadoc en clases principales.
7. Pruebas unitarias simples.
8. H2 integrada.
