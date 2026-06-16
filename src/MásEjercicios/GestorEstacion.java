package MásEjercicios;

import java.util.ArrayList;

public class GestorEstacion {
    private static final double CONSUMO_MAXIMO=8000;
    public static ArrayList<Modulo> almacenamientoObjetos = new ArrayList<>();

    public static void acoplarModuloLaboratorio(Modulo m) throws SobrecargaEnergeticaException{
        double total=0;
        for (Modulo mod : almacenamientoObjetos){
            total+=m.getConsumoBase()+m.consumoExtra();
        }
        double gastoNuevo = m.getConsumoBase()+m.consumoExtra();
        if (total+gastoNuevo>CONSUMO_MAXIMO){
            throw new SobrecargaEnergeticaException("Te pasas de Voltios");
        }
        almacenamientoObjetos.add(m);
    }
}
