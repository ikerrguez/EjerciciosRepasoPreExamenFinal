package Ejercicio5;

public class Recepcionista extends EmpleadoGym{

    private String idiomaPrincipal;

    public Recepcionista(String nombre, double sueldoBase, String idiomaPrincipal) {
        super(nombre, sueldoBase);
        this.idiomaPrincipal = idiomaPrincipal;
    }

    public String getIdiomaPrincipal() {
        return idiomaPrincipal;
    }


    @Override
    public String getRol() {
        return "Recepcionista";
    }

    @Override
    public double calcularPlusProductividad(int horasExtraRealizadas) {
        if (this.idiomaPrincipal.equalsIgnoreCase("Inglés")) {
            return 100;
        }else{
            return 40;
        }
    }
}
