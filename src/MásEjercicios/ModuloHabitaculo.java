package MásEjercicios;

public class ModuloHabitaculo extends Modulo {
    private TipoTripulacion tipoTripulacion;

    public ModuloHabitaculo(String codigo, double consumoBase, TipoTripulacion tipoTripulacion) {
        super(codigo, consumoBase);
        this.tipoTripulacion = tipoTripulacion;
    }

    public TipoTripulacion getTipoTripulacion() {
        return tipoTripulacion;
    }

    @Override
    public double consumoExtra() {
        return this.consumoBase*0.15;
    }
}
