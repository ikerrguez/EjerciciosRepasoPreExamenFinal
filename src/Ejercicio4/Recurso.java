package Ejercicio4;

public abstract class Recurso implements Prestable {
    protected String titulo;
    protected int codigo;

    public Recurso(String titulo, int codigo) {
        this.titulo = titulo;
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getCodigo() {
        return codigo;
    }

    @Override
    public abstract double retrasoDevolucion(int dias);

    public abstract String getTipo();

}

