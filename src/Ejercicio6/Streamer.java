package Ejercicio6;

public class Streamer extends MiembroClub{
    private Plataforma plataforma;

    public Streamer(String nombre, double sueldoBase, Plataforma plataforma) {
        super(nombre, sueldoBase);
        this.plataforma = plataforma;
    }


    @Override
    public String getCategoria() {
        return "Streamer";
    }


    public double calcularPlusSalarial(int torneosGanadosMes) {
        if (this.plataforma == Plataforma.TWITCH) {
            return 150;
        }
        else{
            return 80;
        }
    }
}
