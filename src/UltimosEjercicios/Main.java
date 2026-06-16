package UltimosEjercicios;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        while (true) { // Bucle interactivo infinito solicitado por el examen [cite: 35]
            System.out.println("\n===== GESTIÓN DEL CLUB - FAIR PLAY FINANCIERO =====");
            System.out.println("1. Contratar Jugador");
            System.out.println("2. Contratar Cuerpo Técnico");
            System.out.println("3. Despedir Profesional");
            System.out.println("4. Ver Nóminas Totales");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine()); // Evitamos saltos de línea molestos en el Scanner [cite: 54]
            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor, introduzca un número entero válido.");
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.print("Nombre del jugador: ");
                    String nombreJ = scanner.nextLine();

                    System.out.print("Salario base (€): ");
                    double salarioJ = Double.parseDouble(scanner.nextLine());

                    System.out.print("Posición (PORTERO, DEFENSA, CENTROCAMPISTA, DELANTERO): ");
                    String posInput = scanner.nextLine().toUpperCase().trim();

                    try {
                        // Uso de valueOf para convertir tu String en el Enum Posicion [cite: 55]
                        Posicion posicion = Posicion.valueOf(posInput);

                        // Creación del jugador (Recuerda quitarle el 'abstract' a tu clase Jugador)
                        Jugador nuevoJugador = new Jugador(nombreJ, salarioJ, posicion);

                         //anhadir profesional
                        GestorClubs.anhadirProfesional(nuevoJugador);
                        System.out.println("¡Jugador contratado con éxito!");

                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: La posición introducida no existe.");
                    } catch (PresupuestoExcedidoException e) {
                        System.out.println("[FICHAJE CANCELADO] " + e.getMessage()); // Captura controlada [cite: 39]
                    }
                    break;

                case 2:
                    System.out.print("Nombre del técnico: ");
                    String nombreT = scanner.nextLine();

                    System.out.print("Salario base (€): ");
                    double salarioT = Double.parseDouble(scanner.nextLine());

                    System.out.print("Puesto de trabajo (Ej: Entrenador, Fisioterapeuta): ");
                    String puesto = scanner.nextLine();

                    // Creación del técnico utilizando tu clase Tecnico [cite: 40]
                    Tecnico nuevoTecnico = new Tecnico(nombreT, salarioT, puesto);

                    try {
                        // Llamada a tu método de añadir en el gestor [cite: 41]
                        GestorClubs.anhadirProfesional(nuevoTecnico);
                        System.out.println("¡Miembro del cuerpo técnico contratado con éxito!");
                    } catch (PresupuestoExcedidoException e) {
                        System.out.println("[FICHAJE CANCELADO] " + e.getMessage()); // Captura controlada [cite: 39, 41]
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el nombre del profesional a despedir: ");
                    String nombreDespedir = scanner.nextLine();

                    try {
                        // Llamada a tu método estático que elimina con removeIf y lanza la Unchecked [cite: 42, 43]
                        GestorClubs.eliminarProfesional(nombreDespedir);
                        System.out.println("El profesional ha sido despedido del club.");
                    } catch (ProfesionalNoEncontradoException e) {
                        // Controlamos la RuntimeException para que no rompa el flujo de ejecución [cite: 28, 29]
                        System.out.println("[ERROR] " + e.getMessage());
                    }
                    break;

                case 4:
                    System.out.println("\n--- LISTADO DE NÓMINAS ---");
                    //mostrar nominas
                    GestorClubs.listarProfesionales();
                    break;


                case 5:
                    System.out.println("Saliendo del software de gestión deportiva. ¡Buen viaje!");
                    scanner.close();
                    return; // Finaliza la ejecución rompiendo por completo el bucle while(true) [cite: 47]

                default:
                    System.out.println("Opción no válida. Inténtelo de nuevo.");
            }
        }
    }
}