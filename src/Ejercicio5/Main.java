package Ejercicio5;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- GESTIÓN PREMIUM FITNESS (MAIN SEPARADO) ---");
            System.out.println("1. Contratar Entrenador");
            System.out.println("2. Contratar Recepcionista");
            System.out.println("3. Despedir Empleado");
            System.out.println("4. Mostrar Nóminas del Mes");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            int opcion = scanner.nextInt();
            scanner.nextLine(); // Limpieza de buffer

            switch (opcion) {
                case 1: // CONTRATAR ENTRENADOR
                    try {
                        System.out.print("Nombre del entrenador: ");
                        String nombre = scanner.nextLine();
                        System.out.print("Sueldo Base: ");
                        double sueldo = scanner.nextDouble();
                        scanner.nextLine(); // Limpieza de buffer
                        System.out.print("Especialidad (MUSCULACION, PILATES, CROSSFIT): ");
                        Especialidad esp = Especialidad.valueOf(scanner.nextLine().toUpperCase());

                        // Creamos el objeto
                        Entrenador nuevoEntrenador = new Entrenador(nombre, sueldo, esp);

                        // Invocamos al método de la OTRA clase (GestorGym)
                        GestorGym.contratarEmpleadoGym(nuevoEntrenador);

                        System.out.println("¡Entrenador contratado correctamente!");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: La especialidad no existe.");
                    } catch (PresupuestoSuperadoException e) {
                        System.out.println("Fichaje Cancelado: " + e.getMessage());
                    } catch (InputMismatchException e) { // <--- ¡LA RED DE SEGURIDAD!
                    System.out.println("Error: ¡El sueldo debe ser un número válido! Fichaje cancelado.");
                    scanner.nextLine(); // MUY IMPORTANTE: Limpiamos el buffer porque el String erróneo se quedó atascado dentro del Scanner
                    }
                    break;

                case 2: // CONTRATAR RECEPCIONISTA
                    try {
                        System.out.print("Nombre del recepcionista: ");
                        String nombre = scanner.nextLine();
                        System.out.print("Sueldo Base: ");
                        double sueldo = scanner.nextDouble();
                        scanner.nextLine(); // Limpieza de buffer
                        System.out.print("Idioma principal: ");
                        String idioma = scanner.nextLine();

                        // Creamos el objeto
                        Recepcionista nuevoRecepcionista = new Recepcionista(nombre, sueldo, idioma);

                        // Invocamos al método de la OTRA clase (GestorGym)
                        GestorGym.contratarEmpleadoGym(nuevoRecepcionista);

                        System.out.println("¡Recepcionista contratado correctamente!");
                    } catch (PresupuestoSuperadoException e) {
                        System.out.println("Fichaje Cancelado: " + e.getMessage());
                    }
                    break;

                case 3: // DESPEDIR EMPLEADO
                    try {
                        System.out.print("Nombre del empleado a despedir: ");
                        String nombreBuscar = scanner.nextLine();

                        // Invocamos al método de la OTRA clase (GestorGym)
                        GestorGym.despedirEmpleadoGym(nombreBuscar);

                        System.out.println("El empleado ha sido dado de baja.");
                    } catch (EmpleadoInexistenteException e) {
                        System.out.println("Error en despido: " + e.getMessage());
                    }
                    break;

                case 4: // MOSTRAR NÓMINAS TOTALES
                    System.out.print("Introduce las horas extra globales de este mes: ");
                    int horas = scanner.nextInt();
                    scanner.nextLine(); // Limpieza de buffer

                    // Invocamos al método de la OTRA clase (GestorGym)
                    GestorGym.mostrarNominas(horas);
                    break;

                case 5: // SALIR
                    System.out.println("Cerrando el sistema... ¡Mucho éxito en el examen!");
                    return;

                default:
                    System.out.println("Opción incorrecta.");
            }
        }
    }
}
