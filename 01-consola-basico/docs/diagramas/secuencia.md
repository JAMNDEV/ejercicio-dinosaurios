# UML de Secuencia (Consola)

```mermaid
sequenceDiagram
    participant U as Usuario
    participant A as AppConsola
    participant P as ParqueService
    participant B as BitacoraEventos

    U->>A: Selecciona "Ejecutar ciclo"
    A->>P: ejecutarCiclo()
    P->>P: moverTuristas()
    P->>P: actualizarDinosaurios()
    P->>P: evaluarEventosCriticos()
    P->>B: registrar(evento)
    P-->>A: resumen del ciclo
    A-->>U: imprime secuencia y estado
```
