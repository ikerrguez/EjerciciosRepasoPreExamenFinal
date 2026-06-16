package OtroEjercicio;

import java.util.ArrayList;

public class GestorHangar {
    private static final double PESO_MAXIMO=15000;
    private static ArrayList<Vehiculo> vehiculos= new ArrayList<>();

    public static void añadirVehiculo(Vehiculo v) throws ExcesoPesoException {
        double pesoTotal=0;
        for (Vehiculo vehiculo: vehiculos) {
            pesoTotal+=vehiculo.calcularPesoTotal();
        }
        if (pesoTotal+v.calcularPesoTotal()>PESO_MAXIMO){
            throw new ExcesoPesoException("Te pasas de peso");
        }
        vehiculos.add(v);
    }

    //Un método para retirar un vehículo por su matrícula (aquí se lanza la excepción unchecked). Usa removeIF si o si pero haz genial el resto del metodo, que me vaya 100
    public static void retirarVehiculo(String matricula){
        vehiculos.removeIf(vehiculo -> vehiculo.getMatricula().equals(matricula));
    }

}
