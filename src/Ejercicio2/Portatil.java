package Ejercicio2;

public class Portatil extends Dispositivo{
    private String procesador;

    public Portatil(String marca, double precioBaseReparacion, String procesador) {
        super(marca, precioBaseReparacion);
        this.procesador = procesador;
    }


    @Override
    public String getDetalleDispositivo() {
        return "Portátil con procesador: " + procesador;
    }

    @Override
    public double calcularConsumoWatios() {
        return 45;
    }
}
