package Ejercicio1;

public class Perro extends Animal {
    private Tamanho tamanho;

    public Perro(String nombre, double peso) {
        super(nombre, peso);
    }

    @Override
    public String getDetalleEspecie() {
        return "Perro de tamaño " + tamanho;
    }


    @Override
    public double calcularEspacioNecesario() {
        return getPeso()*0.20;
    }
}
