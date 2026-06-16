package Ejercicio3;

import Ejercicio1.AnimalNoEncontradoException;

import java.util.ArrayList;

public class GestorEscuderia {
    private static final double PRESUPUESTO_MAXIMO=12000;

    private ArrayList<Miembro> pilotoymecanico;

    public GestorEscuderia() {
        this.pilotoymecanico = new ArrayList<>();
    }


    public void ficharMiembro(Miembro m) throws PresupuestoExcedidoException{
        double totalActual=0;
        for(Miembro miembro:pilotoymecanico){
            totalActual+= m.getSalarioBase();
        }
        if(totalActual+m.getSalarioBase()>PRESUPUESTO_MAXIMO){
            throw new PresupuestoExcedidoException("Se pasa de precio");
        }
        pilotoymecanico.add(m);
    }

    public void despedirMiembro(String nombre){
        for(Miembro m:pilotoymecanico){
            if (m.getNombre().equalsIgnoreCase(nombre)){
                pilotoymecanico.remove(m);
                return;
            }
        }
        throw new AnimalNoEncontradoException("No encontrado" + nombre);
    }




}
