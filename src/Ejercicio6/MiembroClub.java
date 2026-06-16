package Ejercicio6;

public abstract class MiembroClub implements Financiable {
    protected String nombre;
    protected double sueldoBase;

    public MiembroClub(String nombre, double sueldoBase) {
        this.nombre = nombre;
        this.sueldoBase = sueldoBase;
    }

    public String getNombre() {
        return nombre;
    }

    public double getSueldoBase() {
        return sueldoBase;
    }

    public abstract String getCategoria();
}
