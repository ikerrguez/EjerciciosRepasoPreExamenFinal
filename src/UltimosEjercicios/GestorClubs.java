package UltimosEjercicios;
import java.util.ArrayList;

public class GestorClubs {
    private static final double PRESUPUESTO_MAXIMO = 10000.0;
    private static ArrayList<Profesional> profesionales = new ArrayList<>();

    public static void anhadirProfesional(Profesional p) throws PresupuestoExcedidoException {
        double gastoActual = 0;
        for (Profesional prof : profesionales) {
            gastoActual += prof.getSalarioBase() + prof.calcularBonificacion();
        }

        double gastoNuevo = p.getSalarioBase() + p.calcularBonificacion();

        if (gastoActual + gastoNuevo > PRESUPUESTO_MAXIMO) {
            throw new PresupuestoExcedidoException("Error: El presupuesto máximo de " + PRESUPUESTO_MAXIMO + "€ sería excedido.");
        }

        profesionales.add(p);
    }
    public static void eliminarProfesional(String nombre) {
        boolean eliminado = profesionales.removeIf(p -> p.getNombre().equalsIgnoreCase(nombre));
        if (!eliminado) {
            throw new ProfesionalNoEncontradoException("El profesional con nombre '" + nombre + "' no existe en el club.");
        }
    }

    public static void listarProfesionales() {
        for (Profesional p : profesionales) {
            System.out.println("Nombre: " + p.getNombre() +
                               " | Salario Total: " + (p.getSalarioBase() + p.calcularBonificacion()) + "€");
        }
    }

}
