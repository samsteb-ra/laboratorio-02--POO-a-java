Bitácora de Sesión Arquitectónica y Code Review: Sistema Agrotech Llano
Fecha de ejecución: Viernes, 21 de agosto de 2026
Materia: Ingeniería de Software I / Programación Orientada a Objetos en Java
Institución: Universidad de los Llanos
Participantes: Estudiante de Ingeniería, IA 1 (ChatGPT - Sesión 1), IA 2 (Gemini - Sesión 2 / Continuación)

1. Contexto Inicial y Configuración del Rol
La sesión inició el viernes 21 de agosto de 2026 a las 08:00 AM. El estudiante presentó la Guía de Laboratorio N.º 1: "Re-Ingeniería y Evolución de Software con POO: De C++ a Java" para el proyecto AgroTech Llano. El objetivo del laboratorio consistía en migrar y refactorizar un sistema de monitoreo agroindustrial aplicando encapsulamiento, abstracción, herencia, polimorfismo y principios SOLID (especialmente OCP), bajo una metodología estricta de evaluación socrática.
El estudiante estableció las reglas de interacción obligatorias para la Inteligencia Artificial:
Prohibición de código solución: La IA no debía escribir clases, métodos ni entregar soluciones completas.
Método Socrático: Responder únicamente con preguntas guía, diagramas conceptuales y detección de inconsistencias lógicas.
Code Review Exigente: Identificar violaciones de encapsulamiento, acoplamiento, malas prácticas y diferencias sintácticas/semánticas con C++.
Enfoque Industrial: Evaluar la mantenibilidad y robustez pensadas para entornos de producción.
Confirmación de rol emitida por la IA:
"Arquitecto Senior listo. Presenta tu análisis de requerimientos."
2. Discusión de Arquitectura: Estructura de Paquetes y Modularidad (IA 1)
08:30 AM — Propuesta Inicial del Estudiante
El estudiante propuso organizar el proyecto dividiendo la estructura en subcarpetas básicas para separar el punto de entrada, los modelos de los sensores y la lógica de monitoreo:
proyecto/
│── ? / Main
│── ? / Sensor, SensorHumedadSuelo, SensorTemperatura
└── ? / EstacionMonitoreo


08:45 AM — Intervención Socrática de IA 1
La IA 1 cuestionó la propuesta solicitando analizar el dominio del problema antes de pensar en la organización de carpetas:
¿Qué responsabilidades tiene cada parte del sistema? ¿Quién representa los datos del negocio vs. quién ejecuta la lógica?
Si se agrega un SensorCalidadAire, ¿en qué carpeta iría y qué impacto tendría en las demás?
¿Es la clase Main parte del dominio o solo un punto de entrada?
¿EstacionMonitoreo representa un sensor o un servicio coordinador?
09:15 AM — Ajuste del Estudiante (Propuesta de Paquetes)
El estudiante refinó su estructura organizando tres paquetes con nombres específicos:
proyecto/
├── agrotech.main
│   └── Principal
├── agrotech.modelo
│   ├── Sensor
│   ├── SensorHumedadSuelo
│   └── SensorTemperatura
└── agrotech.servicio
    └── EstacionMonitoreo


Justificación del estudiante: agrotech.modelo agrupa las entidades del negocio; agrotech.servicio maneja la lógica de administración del conjunto de sensores; y agrotech.main aísla el punto de arranque de la aplicación.
09:35 AM — Cuestionamiento Arquitectónico sobre Cohesión y OCP
La IA 1 profundizó la revisión cuestionando el nombre del paquete servicio y la responsabilidad de EstacionMonitoreo:
¿El nombre servicio representa un concepto del dominio o una capa técnica?
¿Quién es el verdadero dueño del criterio de criticidad? Si el método para detectar sensores críticos requiere evaluar rangos fijos (< 20% para humedad y > 38°C para temperatura), ¿dónde debe residir ese conocimiento: en la estación o en cada tipo de sensor?
Si el conocimiento vive en la estación, agregar nuevos sensores obligaría a modificar EstacionMonitoreo, violando el Principio Abierto/Cerrado (OCP).
3. Primer Code Review: Encapsulamiento, Invariantes y Concurrencia (IA 1)
10:15 AM — Entrega del Borrador Inicial (Cuestiones de Encapsulamiento)
El estudiante presentó un primer borrador en Java para la clase abstracta y sus subclases:
public abstract class Sensor {
    public String id;           // Atributo público expuesto
    public String ubicacion;    // Sin control de modificación
    public boolean activo;

    public Sensor(String id, String ubicacion) {
        this.id = id;
        this.ubicacion = ubicacion;
        this.activo = true;
    }
}

public class SensorHumedadSuelo extends Sensor {
    public double humedadPct;   // Expuesto directamente

    public SensorHumedadSuelo(String id, String ubicacion) {
        super(id, ubicacion);
    }

    public void modificarHumedad(double nuevaHumedad) {
        this.humedadPct = nuevaHumedad;
    }
}


Consulta del estudiante: "¿Mi modelo de abstracción y encapsulamiento en Java previene mutaciones no deseadas del estado del Sensor en un entorno concurrente?"
10:40 AM — Evaluación de Calidad por IA 1
La IA 1 identificó 7 hallazgos críticos de producción:
#
Área
Problema Identificado
Pregunta/Pista Socrática
 
1
Estado Interno
Atributos públicos (id, ubicacion, activo).
¿Qué objeto debe ser propietario del estado? ¿Hay encapsulamiento si se asigna directamente?
2
Inmutabilidad
Identificador mutable.
¿Debería el ID de un sensor cambiar tras instalarse en campo?
3
Consistencia
Valores nulos o inválidos.
¿Puede existir un sensor válido sin ID o ubicación?
4
Validación
humedadPct expuesto sin límites.
¿Quién decide si una humedad de 250% es válida: el sensor o el consumidor?
5
Concurrencia
Mutación no sincronizada desde hilos externos.
Si el Hilo A modifica mientras el Hilo B lee, ¿se garantizan lecturas consistentes?
6
Abstracción
Falta contrato abstracto de lecturas.
¿Qué comportamiento común poseen todos los sensores y cuál debe especializarse?
7
Mantenibilidad
Acoplamiento directo.
¿La clase base conoce detalles específicos de subclases?

11:20 AM — Refactorización y Respuestas del Estudiante
El estudiante refactorizó el código volviendo los atributos privados, eliminando el setter del id para hacerlo inmutable tras la construcción y definiendo el método abstracto tomarLectura() y evaluarEstado() en cada subclase.
La IA 1 validó las mejoras de encapsulamiento pero dejó abierta la pregunta de arquitectura previa al cierre de la primera parte: ¿Protegen los constructores y métodos públicos todas las invariantes frente a entradas nulas o vacías?
4. Transición de Asistente de IA (Límite de Conversación)
Hora del cambio: 01:30 PM
Debido al límite de mensajes del primer hilo de chat (IA 1), el estudiante exportó el historial en PDF e inició una nueva sesión (IA 2 / Gemini), solicitando asumir inmediatamente el mismo rol, exigencias y reglas socráticas sin romper la continuidad del ejercicio.
Confirmación inmediata de IA 2:
"Arquitecto Senior listo. Presenta tu análisis de requerimientos."
5. Profundización Técnica: Despacho Dinámico, Memoria y Colecciones (IA 2)
01:45 PM — Despacho Dinámico vs. Vtable C++ (Borrador "Verde")
El estudiante presentó el siguiente borrador con dudas sobre la resolución de tipos en Java y el riesgo de fugas de memoria:
public class EstacionMonitoreoVerde {
    private Sensor[] sensores = new Sensor[100]; 
    private int contador = 0;

    public void agregarSensor(Sensor s) {
        sensores[contador] = s;
        contador++;
    }

    public void procesar() {
        for (int i = 0; i < contador; i++) {
            if (sensores[i] instanceof SensorHumedadSuelo) {
                SensorHumedadSuelo sh = (SensorHumedadSuelo) sensores[i];
                sh.tomarLectura();
            } else if (sensores[i] instanceof SensorTemperatura) {
                SensorTemperatura st = (SensorTemperatura) sensores[i];
                st.tomarLectura();
            }
        }
    }
}


Consulta a la IA: "¿Cómo gestiona Java el despacho dinámico de métodos (Polimorfismo) internamente a diferencia de las tablas virtuales (vtable) de C++ y qué riesgos de memoria desaparecen con el Garbage Collector?"
02:15 PM — Review Técnico e Internales de la JVM (IA 2)
IA 2 explicó conceptualmente la diferencia arquitectónica de ejecución:
En C++: El polimorfismo es opt-in usando la palabra clave virtual. Se genera una vtable por clase y un puntero vptr por objeto. La liberación requiere delete manual para evitar memory leaks o dangling pointers.
En Java: Todos los métodos de instancia no finales ni privados son virtuales por defecto. La JVM utiliza la instrucción de bytecode invokevirtual para buscar en la vtable / itable hospedada en el Metaspace el puntero exacto a la implementación del Heap.
Garbage Collector: Elimina la necesidad de destrucción manual destruyendo objetos no alcanzables desde las GC Roots (Mark-and-Sweep). Sin embargo, persiste el riesgo de Memory Leaks por referencias retenidas en colecciones de larga vida.
Crítica al código: El uso de instanceof y downcasting invalida el despacho dinámico de la JVM. Además, el arreglo fijo de 100 elementos genera riesgo de desbordamiento (ArrayIndexOutOfBoundsException).
03:00 PM — Refactorización con Colecciones Dinámicas
El estudiante presentó la solución eliminando el arreglo rígido y aplicando polimorfismo directo:
public void procesarLecturas() {
    System.out.println("\n--- PROCESANDO LECTURAS (" + nombre + ") ---");
    for (int i = 0; i < sensores.size(); i++) {
        Sensor s = sensores.get(i);
        if (s.isActivo()) {
            double lectura = s.tomarLectura(); // Despacho dinámico automático
            String estado = s.evaluarEstado();
            System.out.println("ID: " + s.getId() + " | Estado: " + estado);
        }
    }
}


6. Evaluación del Principio Abierto/Cerrado (OCP) y Solución Final (IA 2)
03:30 PM — Análisis de OCP (Borrador "Verde" de Filtrado Crítico)
El estudiante sometió a revisión su método de filtrado de sensores críticos:
public List<Sensor> obtenerSensoresCriticos() {
    List<Sensor> criticos = new ArrayList<>();
    for (int i = 0; i < sensores.size(); i++) {
        Sensor s = sensores.get(i);
        if (s instanceof SensorHumedadSuelo) {
            SensorHumedadSuelo sh = (SensorHumedadSuelo) s;
            if (sh.getHumedadPct() < 20.0) criticos.add(sh);
        } else if (s instanceof SensorTemperatura) {
            SensorTemperatura st = (SensorTemperatura) s;
            if (st.getCelsius() > 38.0) criticos.add(st);
        }
    }
    return criticos;
}


04:00 PM — Evaluación Socrática de OCP y "Feature Envy" (IA 2)
IA 2 cuestionó severamente la lógica:
Violación de OCP: Integrar un SensorCalidadAire requiere modificar EstacionMonitoreoVerde agregando nuevos bloques else if.
Feature Envy & Violación de Encapsulamiento: La estación le "pide" continuamente atributos internos al sensor (getHumedadPct(), getCelsius()) para tomar decisiones. Se debe aplicar el principio "Tell, Don't Ask" (Di, no preguntes).
Fuga de reglas de negocio: Los umbrales de 20% o 38°C están hardcodeados en la estación en lugar de pertenecer al dominio del sensor correspondiente.
04:45 PM — Refactorización Definitiva del Estudiante
El estudiante aplicó delegación polimórfica total. Definición del contrato en la superclase abstracta y consumo limpio en la estación:
// EstacionMonitoreo.java (Versión Definitiva Refactorizada)
package co.agrotech.servicio;

import co.agrotech.modelo.Sensor;
import java.util.ArrayList;
import java.util.List;

public class EstacionMonitoreo {
    private String nombre;
    private List<Sensor> sensores;

    public EstacionMonitoreo(String nombre) {
        this.nombre = nombre;
        this.sensores = new ArrayList<>();
    }

    public void registrarSensor(Sensor sensor) {
        if (sensor != null) {
            sensores.add(sensor);
        }
    }

    public void procesarLecturas() {
        System.out.println("\n--- PROCESANDO LECTURAS (" + nombre + ") ---");
        for (int i = 0; i < sensores.size(); i++) {
            Sensor s = sensores.get(i);
            if (s.isActivo()) {
                double lectura = s.tomarLectura();
                String estado = s.evaluarEstado();
                System.out.println("ID: " + s.getId() + " | Ubicación: " + s.getUbicacion() + 
                                   " | Lectura: " + String.format("%.2f", lectura) + 
                                   " | Estado: " + estado);
            }
        }
    }

    // Cumple OCP: No usa instanceof ni conoce tipos concretos
    public List<Sensor> obtenerSensoresCriticos() {
        List<Sensor> criticos = new ArrayList<>();
        for (int i = 0; i < sensores.size(); i++) {
            Sensor s = sensores.get(i);
            if (s.isActivo() && s.evaluarEstado().equals("CRÍTICO")) {
                criticos.add(s);
            }
        }
        return criticos;
    }

    public List<Sensor> getSensores() {
        return sensores;
    }
}


05:15 PM — Cierre y Hallazgos Finales de Producción (IA 2)
La IA 2 felicitó la resolución de OCP, pero dejó asentados los últimos 2 hallazgos de arquitectura para la siguiente fase de desarrollo industrial:
Fuga de Referencia Mutable en getSensores(): Retornar sensores directamente permite que agentes externos ejecuten getSensores().clear() o agreguen sensores sin pasar por registrarSensor(). Solución requerida: Retornar Collections.unmodifiableList(sensores).
Fragilidad por "Magic Strings": La comparación .equals("CRÍTICO") depende de un texto plano. Si una subclase devuelve "critico" o "CRITICO" (sin tilde), el sistema falla silenciosamente. Solución requerida: Reemplazar los String por un tipo enumerado fuertemente tipado (enum EstadoSensor { NORMAL, CRITICO, ADVERTENCIA }).
7. Conclusión del Día
A las 05:30 PM finalizó la sesión de revisión. Se logró una migración conceptual sólida desde C++ a Java, comprendiendo los mecanismos internos de la JVM ( bytecode invokevirtual, vtable, Garbage Collector) y eliminando el código rígido acoplado a tipos concretos mediante polimorfismo puro y cumplimiento del Principio Abierto/Cerrado (OCP).
