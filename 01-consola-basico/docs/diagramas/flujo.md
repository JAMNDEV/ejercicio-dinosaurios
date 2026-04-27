# Diagrama de Flujo (Consola)

```mermaid
flowchart TD
    A[Iniciar AppConsola] --> B[Cargar properties]
    B --> C[Inicializar ParqueService]
    C --> D{Menu}
    D -->|Registrar turista| E[Validar datos y crear turista]
    D -->|Registrar dinosaurio| F[Crear dino con factory]
    D -->|Ciclo manual| G[Ejecutar 1 ciclo]
    D -->|Ciclos automaticos| H[Ejecutar N ciclos]
    G --> I[Imprimir resumen]
    H --> I
    E --> D
    F --> D
    I --> D
    D -->|Salir| J[Fin]
```
