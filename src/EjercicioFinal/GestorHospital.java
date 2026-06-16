package EjercicioFinal;

import java.util.ArrayList;

public class GestorHospital {

    private static final double PESO_MAX_SALA = 60.0;
    private static ArrayList<Animal> salaObservacion = new ArrayList<>();

    public static void ingresarAnimal(Animal nuevo) throws Exception {
        double pesoAnimales = 0;
        for (Animal animal : salaObservacion) {
            pesoAnimales = pesoAnimales + animal.getPeso();
        }
            if (pesoAnimales + nuevo.getPeso() > PESO_MAX_SALA) {
                throw new Exception("Sala llena por peso");
            }
            salaObservacion.add(nuevo);
        }

    public static void darDeAlta(String nombre) {
        int tamanio = salaObservacion.size();
        salaObservacion.removeIf(animal -> animal.getNombre().equalsIgnoreCase(nombre));
        if (salaObservacion.size() == tamanio) {
            throw new IllegalArgumentException("El animal no estab ingresado");
        }
    }

    public static void mostrarTratamientos(int diasGlobales) {
        if (salaObservacion.isEmpty()) {
            System.out.println("No hay ningún animal ingresado en la sala.");
            return;
        }

        // Bucle de salvación de nota: limpio, rápido y polimórfico
        for (Animal a : salaObservacion) {
            System.out.println("Animal: " + a.getNombre() +
                    " | Peso: " + a.getPeso() + "kg" +
                    " | Precio Tratamiento: " + a.calcularPrecioTratamiento(diasGlobales) + "€");
        }
    }
}
