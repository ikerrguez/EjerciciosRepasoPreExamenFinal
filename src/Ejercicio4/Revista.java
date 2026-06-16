package Ejercicio4;

public class Revista extends Recurso {

    private int numeroEdicion;

    public Revista(String titulo, int codigo, int numeroEdicion) {
        super(titulo, codigo);
        this.numeroEdicion = numeroEdicion;
    }

    public int getNumeroEdicion() {
        return numeroEdicion;
    }


    @Override
    public double retrasoDevolucion(int dias) {
        return dias *1;
    }

    @Override
    public String getTipo() {
        return "Revista";
    }
}
