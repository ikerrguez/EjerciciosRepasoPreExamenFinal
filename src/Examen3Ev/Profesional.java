package Examen3Ev;

public abstract class Profesional implements Bonificable {
    protected String nombre;
    protected double salarioBase;

    public Profesional(String nombre, double salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    public String getNombre() {
        return nombre;
    }

    public double getSalarioBase() {
        return salarioBase;
    }
}
