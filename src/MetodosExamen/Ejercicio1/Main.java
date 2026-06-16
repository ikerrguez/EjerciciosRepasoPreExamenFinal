package MetodosExamen.Ejercicio1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ponemos el while(true) para que el menú se repita hasta que elijan Salir
        while (true) {
            System.out.println("\n-- MENÚ INTERACTIVO --");
            System.out.println("1. Registrar Cliente");
            System.out.println("2. Salir");
            System.out.print("Elige una opción: ");

            int opcion = sc.nextInt();
            sc.nextLine(); // Limpieza de buffer crucial tras leer un número

            switch (opcion) {
                case 1:
                    // Ponemos el try-catch aquí dentro para que, si falla, el menú continúe
                    try {
                        System.out.print("Ingresa el nombre del Cliente: ");
                        String nombre = sc.nextLine();
                        System.out.print("Ingresa la edad del Cliente: ");
                        int edad = sc.nextInt();
                        sc.nextLine(); // Limpieza de buffer

                        // Creamos un único cliente con los datos introducidos
                        Cliente cliente = new Cliente(nombre, edad);

                        // Invocamos al método del Gestor
                        GestorDiscoteca.admitirCliente(cliente);
                        System.out.println("¡Cliente registrado exitosamente!");

                    } catch (AforoCompletoException e) {
                        // Captura el error de aforo, lo muestra, pero el bucle while sigue vivo
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 2:
                    System.out.println("Saliendo del programa...");
                    sc.close();
                    return; // Termina el método main y el programa se cierra de forma limpia

                default:
                    System.out.println("Opción incorrecta.");
            }
        }
    }
}