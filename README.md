## laboratorio-02--POO-a-java

## AgroTech Llano — Módulo de Telemetría Agroindustrial

Plataforma en Java orientada al procesamiento de métricas de campo en tiempo real para la gestión agrícola de precisión en la Orinoquía.

## Resumen Ejecutivo
Esta solución implementa la capa de dominio encargada de coordinar y procesar datos provenientes de dispositivos distribuidos en terreno. A través de un punto central de recepción, el software captura telemetría, administra el estado de los componentes físicos y detecta condiciones operativas anómalas de manera desacoplada.

## Pilares de Arquitectura y Diseño
Abstracción y Encapsulación Protegida: Campos privados con mutabilidad restringida mediante miembros final y validación de nulabilidad durante la inicialización.

## Polimorfismo Operativo: Evaluación de estados y simulación de datos adaptada a cada dispositivo mediante el uso de @Override y despacho dinámico.

Extensibilidad (OCP): La incorporación de nuevos tipos de dispositivos no requiere modificar la lógica interna de recopilación o alerta de la estación.

## Anexos y Registro del Laboratorio
PROMPTS.md: Bitácora de iteraciones y consultas estructuradas utilizadas para guiar la construcción del código a lo largo de las distintas etapas del reto.

REVIEW.md: Dictamen técnico y hallazgos resultantes de la inspección estática del código.

```text
Arbolado del Proyecto
Plaintext
├── laboratorio-02-POO-a-java/
│                       └── agrotech/
│                               ├── modelo/
│                               │   ├── Sensor.java
│                               │   ├── SensorHumedadSuelo.java
│                               │   └── SensorTemperatura.java
│                               ├── servicio/
│                               │   └── EstacionMonitoreo.java
│                               └── main/
│                                   └── Principal.java
├── PROMPTS.md
├── REVIEW.md
└── README.md

