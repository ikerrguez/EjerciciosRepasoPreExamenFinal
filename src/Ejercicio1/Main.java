package Ejercicio1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestorRefugio gestor = new GestorRefugio();
        boolean salir = false;

        while (!salir) {
        System.out.println("--MENÚ INTERACTIVO--");
        System.out.println("Tienes 5 opciones:");
        System.out.println("1. Agregar perro");
        System.out.println("2. Agregar gato");
        System.out.println("3. Dar en adopción(Borrar)");
        System.out.println("4. Mostrar estado del refugio");
        System.out.println("5. Salir");

        int opcion = sc.nextInt();
        switch (opcion) {
            case 1:
                System.out.println("Agregando el perro...");
                System.out.println("Dime su nombre");
                String nombre = sc.next();
                System.out.println("Dime su peso");
                double peso = sc.nextDouble();
                break;

            case 2:


        }


        }

    }
}
