# Diagrama de Flujo (Spring Boot)

```mermaid
flowchart TD
    A[Inicio app] --> B[Cargar application.yml]
    B --> C[Bootstrap inicial]
    C --> D[API recibe request]
    D --> E{Tipo de operacion}
    E -->|Alta turista| F[Persistir turista]
    E -->|Alta dinosaurio| G[Factory + persistencia]
    E -->|Ciclo simulacion| H[Actualizar estado general]
    H --> I[Registrar eventos]
    I --> J[Persistir eventos en H2]
    J --> K[Retornar resumen]
    F --> K
    G --> K
```
