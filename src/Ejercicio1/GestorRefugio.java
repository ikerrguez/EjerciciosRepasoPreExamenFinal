package Ejercicio1;

import java.util.ArrayList;

public class GestorRefugio {
    private static final double CAPACIDAD_MAXIMA_M2 = 50.0;
    private ArrayList<Animal> animales;

    public GestorRefugio() {
        this.animales = new ArrayList<>();
    }

    void ingresarAnimal(Animal nuevoAnimal) throws CapacidadExcedidaException {
        double espacioFuturo = nuevoAnimal.calcularEspacioNecesario();

        for (Animal animal : animales) {
            espacioFuturo = espacioFuturo + animal.calcularEspacioNecesario();
        }
        if (espacioFuturo > CAPACIDAD_MAXIMA_M2) {
            throw new CapacidadExcedidaException("No hay espacio para " + nuevoAnimal.getNombre());
        }

        animales.add(nuevoAnimal);
        System.out.println(nuevoAnimal.getNombre() + " se ha ingresado correctamente");
    }

    void darEnAdopcion(String nombre) {
        boolean borradoExitoso = animales.removeIf(animal -> animal.getNombre().equalsIgnoreCase(nombre));
        if (!borradoExitoso) {
            throw new AnimalNoEncontradoException("El animal " + nombre + " no está registrado");
        }
        System.out.println("ENHORABUENA" + nombre + " se ha dado en adopción y tiene un nuevo hogar");
    }

    void mostrarOcupacionTotal() {
        double espacioTotal = 0;

        System.out.println("ESTADO ACTUAL DEL REFUGIO");
        for (Animal a : animales) {
            // Extraemos lo que ocupa el animal actual
            double espacioAnimal = a.calcularEspacioNecesario();

            // Lo sumamos a nuestra bolsa/acumulador
            espacioTotal += espacioAnimal;

            // 3. LA IMPRESIÓN LIMPIA
            System.out.printf("Nombre: %s | %s | Espacio: %.2f m²\n",
                    a.getNombre(), a.getDetalleEspecie(), espacioAnimal);
        }

        // 4. EL RESULTADO FINAL
        System.out.printf("ESPACIO TOTAL OCUPADO: %.2f m² / 50.00 m²\n", espacioTotal);
    }
}
