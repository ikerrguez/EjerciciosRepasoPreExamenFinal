package MásEjercicios;

public class ModuloLaboratorio extends Modulo{
    private String especialidad;

    public ModuloLaboratorio(String codigo, double consumoBase, String especialidad) {
        super(codigo, consumoBase);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    @Override
    public double consumoExtra() {
        return 150;
    }
}
