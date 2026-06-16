package Ejercicio2;

public abstract class Dispositivo implements Consumible {
    protected String marca;
    protected double precioBaseReparacion;

    public Dispositivo(String marca, double precioBaseReparacion) {
        this.marca = marca;
        this.precioBaseReparacion = precioBaseReparacion;
    }

    public String getMarca() {
        return marca;
    }

    public double getPrecioBaseReparacion() {
        return precioBaseReparacion;
    }

    public abstract String getDetalleDispositivo();
}
