package EjercicioFinal;

public class Perro extends Animal {
    public Perro(String nombre, double peso) {
        super(nombre, peso);
    }

    @Override
    public double calcularPrecioTratamiento(int diasIngresado) {
        return 15*diasIngresado;
    }
}
