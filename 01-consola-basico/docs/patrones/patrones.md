# Patrones de Diseno Aplicados (Consola)

## 1. Singleton

Clase: `BitacoraEventos`

Motivo:

1. Evita multiples bitacoras inconsistentes.
2. Centraliza el registro de eventos de toda la simulacion.

## 2. Factory

Clase: `DinosaurioFactory`

Motivo:

1. Separa la logica de creacion de `Carnivoro` y `Herbivoro`.
2. Facilita agregar nuevos tipos sin romper el flujo principal.
