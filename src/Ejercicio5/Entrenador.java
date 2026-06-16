package Ejercicio5;

public class Entrenador extends EmpleadoGym{
    private Especialidad especialidad;

    public Entrenador(String nombre, double sueldoBase, Especialidad especialidad) {
        super(nombre, sueldoBase);
        this.especialidad = especialidad;
    }

    public Especialidad getEspecialidad() {
        return especialidad;
    }


    @Override
    public String getRol() {
        return "Entrenador";
    }

    @Override
    public double calcularPlusProductividad(int horasExtraRealizadas) {
        return horasExtraRealizadas*20;
    }
}
