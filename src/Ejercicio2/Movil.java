package Ejercicio2;

public class Movil extends Dispositivo {
    private Gama gama;

    public Movil(String marca, double precioBaseReparacion, Gama gama) {
        super(marca, precioBaseReparacion);
        this.gama = gama;
    }

    @Override
    public String getDetalleDispositivo() {
        return "Móvil de Gama: " + gama;
    }

    @Override
    public double calcularConsumoWatios() {
        return precioBaseReparacion*0.5;
    }
}
