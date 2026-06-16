package EjercicioHospital;

public class Enfermero extends PersonalSanitario{
    private String turno;

    public Enfermero(String nombre, double sueldoBase, String turno) {
        super(nombre, sueldoBase);
        this.turno = turno;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }


    @Override
    public double calcularSuplementoEconomico() {
        return 250;
    }
}
