package co.agrotech.servicio;

import co.agrotech.modelo.Sensor;
import co.agrotech.modelo.SensorHumedadSuelo;
import co.agrotech.modelo.SensorTemperatura;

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
            System.out.println("Sensor " + sensor.getId() + " registrado exitosamente.");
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

    public List<Sensor> obtenerSensoresCriticos() {
        List<Sensor> criticos = new ArrayList<>();
        
        for (int i = 0; i < sensores.size(); i++) {
            Sensor s = sensores.get(i);
            if (s.isActivo()) {
                String estado = s.evaluarEstado();
                if (estado.equals("CRÍTICO")) {
                    criticos.add(s);
                }
            }
        }
        return criticos;
    }

    public List<Sensor> getSensores() {
        return sensores;
    }
}