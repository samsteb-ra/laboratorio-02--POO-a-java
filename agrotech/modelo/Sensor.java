package agrotech.modelo;

public abstract class Sensor {
    private String id;
    private String ubicacion;
    private boolean activo;

    public Sensor(String id, String ubicacion) {
        this.id = id;
        this.ubicacion = ubicacion;
        this.activo = true;
    }

    public abstract double tomarLectura();
    public abstract String evaluarEstado();

    public String getId() {
        return id;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}