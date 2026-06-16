package MetodosExamen.Ejercicio2;

import java.util.ArrayList;

public class GestorTaller {
    ArrayList<Vehiculo> vehiculos = new ArrayList<>();

    public void entregarVehiculo(String matricula) throws VehiculoNoEncontradoException {
        for (Vehiculo vehiculo : vehiculos) {
            if (vehiculo.getMatricula().equalsIgnoreCase(matricula)) {
                vehiculos.remove(vehiculo);
                return;
            }
        }
        throw new VehiculoNoEncontradoException("El vehiculo con " + matricula + " no existe");
    }
}
