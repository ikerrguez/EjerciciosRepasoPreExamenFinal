package Ejercicio6;

public class JugadorEsports extends MiembroClub{
    private String rol;

    public JugadorEsports(String nombre, double sueldoBase, String rol) {
        super(nombre, sueldoBase);
        this.rol = rol;
    }

    @Override
    public String getCategoria() {
        return "Jugador Esports";
    }

    @Override
    public double calcularPlusSalarial(int torneosGanadosMes) {
        return torneosGanadosMes*250;
    }
}
