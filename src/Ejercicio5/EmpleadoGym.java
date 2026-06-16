package Ejercicio5;

public abstract class EmpleadoGym implements Incentivable {
    protected String nombre;
    protected double sueldoBase;

    public EmpleadoGym(String nombre, double sueldoBase) {
        this.nombre = nombre;
        this.sueldoBase = sueldoBase;
    }

    public String getNombre() {
        return nombre;
    }

    public double getSueldoBase() {
        return sueldoBase;
    }

    public abstract String getRol();
}
