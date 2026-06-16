package OtroEjercicio;

public abstract class Vehiculo implements Pesable{
    protected String matricula;
    protected double pesoChasis;

    public Vehiculo(String matricula, double pesoChasis) {
        this.matricula = matricula;
        this.pesoChasis = pesoChasis;
    }

    public String getMatricula() {
        return matricula;
    }

    public double getPesoChasis() {
        return pesoChasis;
    }


}
