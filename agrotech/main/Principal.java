package agrotech.main;

import agrotech.modelo.Sensor;
import agrotech.modelo.SensorHumedadSuelo;
import agrotech.modelo.SensorTemperatura;
import agrotech.servicio.EstacionMonitoreo;

import java.util.List;

public class Principal {
    public static void main(String[] args) {
        // Crear la estación
        EstacionMonitoreo estacion = new EstacionMonitoreo("Estación Central Orinoquía");

        // Crear sensores
        SensorHumedadSuelo sh1 = new SensorHumedadSuelo("SH-001", "Lote A - Puerto López");
        SensorTemperatura st1 = new SensorTemperatura("ST-001", "Lote A - Puerto López");
        SensorHumedadSuelo sh2 = new SensorHumedadSuelo("SH-002", "Lote B - Villavicencio");
        SensorTemperatura st2 = new SensorTemperatura("ST-002", "Lote B - Villavicencio");

        // Registrar sensores
        estacion.registrarSensor(sh1);
        estacion.registrarSensor(st1);
        estacion.registrarSensor(sh2);
        estacion.registrarSensor(st2);

        // Tomar y procesar lecturas
        estacion.procesarLecturas();

        // Obtener y mostrar reporte crítico
        System.out.println("\n--- ALERTAS CRÍTICAS DETECTADAS ---");
        List<Sensor> sensoresCriticos = estacion.obtenerSensoresCriticos();
        
        if (sensoresCriticos.isEmpty()) {
            System.out.println("No hay sensores en estado crítico.");
        } else {
            for (int i = 0; i < sensoresCriticos.size(); i++) {
                Sensor s = sensoresCriticos.get(i);
                System.out.println("[ALERTA] Sensor " + s.getId() + " en " + s.getUbicacion() + " requiere atención.");
            }
        }
    }
}