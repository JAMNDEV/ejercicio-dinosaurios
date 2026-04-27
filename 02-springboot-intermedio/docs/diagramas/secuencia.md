# UML de Secuencia (Spring Boot)

```mermaid
sequenceDiagram
    participant C as Cliente
    participant API as ParqueController
    participant S as SimulacionService
    participant DB as Repositorios JPA
    participant EV as RegistroEventosService

    C->>API: POST /api/simulacion/ciclos?cantidad=1
    API->>S: ejecutarCiclos(1)
    S->>DB: leer turistas y dinosaurios
    S->>S: aplicar reglas de simulacion
    S->>EV: registrar eventos
    EV->>DB: guardar bitacora
    S-->>API: ResumenMonitoreoResponse
    API-->>C: JSON con resumen
```
