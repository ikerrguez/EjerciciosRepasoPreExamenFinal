package UltimosEjercicios;

public class Tecnico extends Profesional{
    private String puesto;

    public Tecnico(String nombre, double salarioBase, String puesto) {
        super(nombre, salarioBase);
        this.puesto = puesto;
    }

    public String getPuesto() {
        return puesto;
    }

    @Override
    public double calcularBonificacion() {
        return 200.0;
    }
}
