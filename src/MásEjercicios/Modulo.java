package MásEjercicios;

public abstract class Modulo implements Eficiente{
    protected String codigo;
    protected double consumoBase;

    public Modulo(String codigo, double consumoBase) {
        this.codigo = codigo;
        this.consumoBase = consumoBase;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getConsumoBase() {
        return consumoBase;
    }
}
