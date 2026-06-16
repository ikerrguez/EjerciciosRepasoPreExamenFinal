package OtroEjercicio;

public class NaveCarga extends Vehiculo {
    private double toneladasMaterial;

    public NaveCarga(String matricula, double pesoChasis, double toneladasMaterial) {
        super(matricula, pesoChasis);
        this.toneladasMaterial = toneladasMaterial;
    }

    public double getToneladasMaterial() {
        return toneladasMaterial;
    }

    @Override
    public double calcularPesoTotal() {
        return getPesoChasis()+2*getToneladasMaterial();
    }
}
