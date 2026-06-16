package Ejercicio3;

public class Mecanico extends Miembro{
    private String especialidad;

    public Mecanico(String nombre, double salarioBase, String especialidad) {
        super(nombre, salarioBase);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    @Override
    public double bonusMensual() {
        return 300;
    }
}
