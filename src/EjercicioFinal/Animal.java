package EjercicioFinal;

public abstract class Animal implements Tratable {
    protected String nombre;
    protected double peso;

    public Animal(String nombre, double peso) {
        this.nombre = nombre;
        this.peso = peso;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPeso() {
        return peso;
    }


}
