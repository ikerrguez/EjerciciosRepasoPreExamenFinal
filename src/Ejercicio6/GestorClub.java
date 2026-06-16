package Ejercicio6;

import java.util.ArrayList;

public class GestorClub {
    public static final double PRESUPUESTO_MAX=10000;
    public static ArrayList<MiembroClub> jugadoresystreamers= new ArrayList();

    public static void contratarMiembo(MiembroClub nuevo) throws TopeSalarialException{
        double gastoActualCalculado=0;
        for (MiembroClub miembro : jugadoresystreamers) {
            gastoActualCalculado = gastoActualCalculado + miembro.getSueldoBase();
        }
        if(gastoActualCalculado+nuevo.getSueldoBase()>PRESUPUESTO_MAX){
            throw new TopeSalarialException("Te has pasado de presupuesto");
        }
        jugadoresystreamers.add(nuevo);
    }


    public static void despedirMiembro(String nombre){
        int tamanhoActual =  jugadoresystreamers.size();

        jugadoresystreamers.removeIf(miembro -> miembro.getNombre().equalsIgnoreCase(nombre));

        if (jugadoresystreamers.size()==tamanhoActual){
            throw new IllegalArgumentException("No existe ningún miembro en el club llamado: " + nombre);
        }
    }



    public static void mostrarNominas(int torneosGlobales){
        if (jugadoresystreamers.isEmpty()){
            System.out.println("No hay ningún miembro registrado");
        }
        double gastoTotalClub=0;
        for (MiembroClub m : jugadoresystreamers) {
            double plus= m.calcularPlusSalarial(torneosGlobales);
            double sueldoFinal= m.getSueldoBase()+plus;

            gastoTotalClub= gastoTotalClub+sueldoFinal;
            System.out.println("Nombre"+m.getNombre()+"Categoria"+m.getCategoria()+"Sueldo Total"+sueldoFinal +"base"+m.getSueldoBase()+"plus"+plus);
        }
        System.out.println("-------------------------------");
        System.out.println(gastoTotalClub+PRESUPUESTO_MAX+ "euros");

    }


}
