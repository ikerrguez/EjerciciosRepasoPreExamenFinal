package Ejercicio5;

import java.util.ArrayList;

public class GestorGym {
    private static final double PRESUPUESTO_MAX_GYM = 8500;

    private static ArrayList<EmpleadoGym> entrenadoresyrecepcionistas= new ArrayList();


    public static void contratarEmpleadoGym(EmpleadoGym nuevo) throws PresupuestoSuperadoException {
        double gastoActual=0;
        for (EmpleadoGym emp : entrenadoresyrecepcionistas) {
            gastoActual+=emp.getSueldoBase();
        }
        if (gastoActual+ nuevo.getSueldoBase() > PRESUPUESTO_MAX_GYM) {
            throw new PresupuestoSuperadoException("Te pasas de precio nen");
        }
        entrenadoresyrecepcionistas.add(nuevo);
    }

    public static void despedirEmpleadoGym(String nombre){
        for (EmpleadoGym emp : entrenadoresyrecepcionistas) {
            if (emp.getNombre().equals(nombre)) {
                entrenadoresyrecepcionistas.remove(emp);
                return;
            }
        }
        throw new EmpleadoInexistenteException("No existe ningún empleaado llamado " +nombre);
    }

    public static void mostrarNominas(int horasExtraRealizadas) {
        double gastoTotalMes=0;
        for (EmpleadoGym emp : entrenadoresyrecepcionistas) {
            double plus= emp.calcularPlusProductividad(horasExtraRealizadas);
            double saldoFinal= emp.getSueldoBase()+plus;
            gastoTotalMes+=saldoFinal;
            System.out.println("Saldo final de: "+saldoFinal);
        }
        System.out.println("El gasto total del gym al mes fue de: "+gastoTotalMes);


    }
}