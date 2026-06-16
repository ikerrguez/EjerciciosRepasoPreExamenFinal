package EjercicioHospital;

public class Medico extends PersonalSanitario{
    private Especialidad especialidad;

    public Medico(String nombre, double sueldoBase, Especialidad especialidad) {
        super(nombre, sueldoBase);
        this.especialidad = especialidad;
    }

    public Especialidad getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(Especialidad especialidad) {
        this.especialidad = especialidad;
    }


    @Override
    public double calcularSuplementoEconomico() {
        return sueldoBase*0.15;
    }
}
