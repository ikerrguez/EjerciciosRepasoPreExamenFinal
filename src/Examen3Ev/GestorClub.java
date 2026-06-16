package Examen3Ev;

import java.util.ArrayList;

public class GestorClub {
    private static final int PRESPUESTO_MAX= 10000;
    private static ArrayList<Profesional> jugadoresytecnicos= new ArrayList<>();

    public static void contratarProfesional(Profesional p) throws PresupuestoExcedidoException {
        double gastoSaldoActual=0;
        for (Profesional profesional: jugadoresytecnicos) {
            gastoSaldoActual= gastoSaldoActual+ profesional.getSalarioBase();
        }
        if (gastoSaldoActual+ p.getSalarioBase()>PRESPUESTO_MAX) {
            throw new PresupuestoExcedidoException("Te excedes de pasta");
        }
        jugadoresytecnicos.add(p);
    }
}
