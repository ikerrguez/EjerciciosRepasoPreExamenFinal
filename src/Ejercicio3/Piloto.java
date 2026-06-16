package Ejercicio3;

public class Piloto extends Miembro{
    private Categoria categoria;

    public Piloto(String nombre, double salarioBase, Categoria categoria) {
        super(nombre, salarioBase);
        this.categoria = categoria;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    @Override
    public double bonusMensual() {
        return salarioBase*0.20;
    }
}
