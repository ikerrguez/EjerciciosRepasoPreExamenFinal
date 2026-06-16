package Ejercicio1;

public class Gato extends Animal{
    private String raza;

    public Gato(String nombre, double peso) {
        super(nombre, peso);
        this.raza = raza;
    }


    @Override
    public String getDetalleEspecie() {
        return "Gato de raza " + raza;
    }

    @Override
    public double calcularEspacioNecesario() {
        return 1.5;
    }
}
