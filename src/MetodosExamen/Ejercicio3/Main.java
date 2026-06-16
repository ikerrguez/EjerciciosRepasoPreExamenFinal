package MetodosExamen.Ejercicio3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Metemos unos canales de prueba nada más arrancar para testear el programa
        GestorStreaming.agregarCanalStream(new CanalStream("Ibai", 15000));
        GestorStreaming.agregarCanalStream(new CanalStream("ElXokas", 8000));
        GestorStreaming.agregarCanalStream(new CanalStream("StreamerPequeño", 500));

        while (true) {
            System.out.println("\n--- PANEL DE CONTROL STREAMING ---");
            System.out.println("1. Limpiar Canales Inactivos");
            System.out.println("2. Salir");
            System.out.print("Elige una opción: ");

            int opcion = sc.nextInt();
            sc.nextLine(); // Limpieza de buffer obligatoria

            switch (opcion) {
                case 1:
                    try {
                        System.out.print("Introduce el mínimo de seguidores para mantener un canal vivo: ");
                        int minimo = sc.nextInt();
                        sc.nextLine(); // Limpieza de buffer

                        // INVOCAMOS AL MÉTODO DEL GESTOR
                        GestorStreaming.limpiarCanalesInactivos(minimo);

                        // Si no salta la excepción, significa que sí se borró algo
                        System.out.println("¡Limpieza completada! Los canales inactivos han sido eliminados.");

                    } catch (NingunCanalBorradoException e) {
                        // Si nadie cumplía la condición de tener menos seguidores, saltará aquí
                        System.out.println("Operación Cancelada: " + e.getMessage());
                    }
                    break;

                case 2:
                    System.out.println("Saliendo del sistema de streaming...");
                    sc.close();
                    return;

                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
}