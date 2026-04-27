# Patrones de Diseno Aplicados (Spring Boot)

## 1. Singleton

Clase: `SistemaEnergia`

Motivo:

1. Existe una sola fuente de verdad para el nivel de energia.
2. Evita estados inconsistentes de energia entre servicios.

## 2. Factory

Clase: `DinosaurioFactoryService`

Motivo:

1. Centraliza reglas de construccion de dinosaurios por tipo.
2. Facilita extender la creacion sin tocar controladores.

## 3. Observer

Componentes: `RegistroEventosService` + `EventoMonitoreoListener`

Motivo:

1. La simulacion publica eventos sin acoplarse al consumidor.
2. El listener reacciona a eventos de negocio en tiempo real.
