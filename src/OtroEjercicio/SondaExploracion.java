package OtroEjercicio;

public class SondaExploracion extends Vehiculo{
    private TipoSensor tipoSensor;

    public SondaExploracion(String matricula, double pesoChasis, TipoSensor tipoSensor) {
        super(matricula, pesoChasis);
        this.tipoSensor = tipoSensor;
    }

    public TipoSensor getTipoSensor() {
        return tipoSensor;
    }

    @Override
    public double calcularPesoTotal() {
        return getPesoChasis()+50;
    }
}
