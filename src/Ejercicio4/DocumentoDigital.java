package Ejercicio4;

public class DocumentoDigital extends Recurso{
    private String formato;

    public DocumentoDigital(String titulo, int codigo, String formato) {
        super(titulo, codigo);
        this.formato = formato;
    }


    @Override
    public double retrasoDevolucion(int dias) {
        return 0;
    }

    @Override
    public String getTipo() {
        return "Documento Digital";
    }
}
