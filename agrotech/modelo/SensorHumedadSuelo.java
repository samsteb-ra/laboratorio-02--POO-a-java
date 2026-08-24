package co.agrotech.modelo;

import java.util.Random;

public class SensorHumedadSuelo extends Sensor {
    private double humedadPct;

    public SensorHumedadSuelo(String id, String ubicacion) {
        super(id, ubicacion);
        this.humedadPct = 0.0;
    }

    @Override
    public double tomarLectura() {
        Random random = new Random();
        // Genera valor entre 0.0 y 100.0
        this.humedadPct = random.nextDouble() * 100.0;
        return this.humedadPct;
    }

    @Override
    public String evaluarEstado() {
        if (this.humedadPct < 20.0) {
            return "CRÍTICO";
        }
        return "NORMAL";
    }

    public double getHumedadPct() {
        return humedadPct;
    }
}