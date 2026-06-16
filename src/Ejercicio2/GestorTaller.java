package Ejercicio2;

import java.util.ArrayList;

public class GestorTaller {
    private static final int POTENCIA_MAXIMA_WATIOS= 200;
    private ArrayList<Dispositivo> bancoPruebas;

    public GestorTaller(ArrayList<Dispositivo> bancoPruebas) {
        this.bancoPruebas = new ArrayList<>();
    }

    void conectarDispositivo(Dispositivo d) throws PotenciaExcedidaException {
        double potenciaFutura= d.calcularConsumoWatios();
        for (Dispositivo dispositivo : bancoPruebas) {
            potenciaFutura += dispositivo.calcularConsumoWatios();
        }
        if (potenciaFutura>POTENCIA_MAXIMA_WATIOS){
            throw new PotenciaExcedidaException("Potencia excedida!");
        }
        bancoPruebas.add(d);


    }
}
