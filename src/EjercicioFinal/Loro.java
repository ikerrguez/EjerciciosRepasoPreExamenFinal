package EjercicioFinal;

public class Loro extends Animal{

    public Loro(String nombre, double peso) {
        super(nombre, peso);
    }

    @Override
    public double calcularPrecioTratamiento(int diasIngresado) {
        return 30;
    }
}
