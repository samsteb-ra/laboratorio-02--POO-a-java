package co.agrotech.modelo;

import java.util.Random;

public class SensorTemperatura extends Sensor {
    private double celsius;

    public SensorTemperatura(String id, String ubicacion) {
        super(id, ubicacion);
        this.celsius = 0.0;
    }

    @Override
    public double tomarLectura() {
        Random random = new Random();
        // Genera valor entre 15.0 y 45.0
        this.celsius = 15.0 + (random.nextDouble() * 30.0);
        return this.celsius;
    }

    @Override
    public String evaluarEstado() {
        if (this.celsius > 38.0) {
            return "CRÍTICO";
        }
        return "NORMAL";
    }

    public double getCelsius() {
        return celsius;
    }
}