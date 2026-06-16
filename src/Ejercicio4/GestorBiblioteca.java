package Ejercicio4;

import java.util.ArrayList;

public class GestorBiblioteca {
    private static final int MAX_RECURSOS=5;

    private ArrayList<Recurso> recursos;

    public GestorBiblioteca() {
        recursos = new ArrayList<>();
    }

    public void anhadirRecurso(Recurso r) throws AlmacenamientoLlenoExcepcion {
        if (recursos.size() >= MAX_RECURSOS) {
            throw new AlmacenamientoLlenoExcepcion("No hay espacio");
        }
        recursos.add(r);
    }

    public void eliminarRecurso(int codigo) {
        for (Recurso r : recursos) {
            if (r.getCodigo() == codigo) {
                recursos.remove(r);
                return;
            }
            throw new RecursoNoEncontradoExcepcion("El recurso no existe");
        }
    }

    public void mostrarRecursos(){
        for (Recurso r : recursos) {
            System.out.println(r.getTipo()+ " - " +r.getTitulo() + " - " + r.getCodigo());
        }
    }

    public double calcularDiasRetraso(int dias){
        double total =0;
        for (Recurso r : recursos) {
            total+= r.retrasoDevolucion(dias);
        }
        return total;
    }
}
