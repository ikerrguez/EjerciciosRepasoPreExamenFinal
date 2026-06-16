package Ejercicio4;

public class Libro extends Recurso {
    private String autor;

    public Libro(String titulo, int codigo, String autor) {
        super(titulo, codigo);
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
    }

    @Override
    public double retrasoDevolucion(int dias) {
        return dias * 2;
    }

    @Override
    public String getTipo() {
        return "Libro";
    }
}
