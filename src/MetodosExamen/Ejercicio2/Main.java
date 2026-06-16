package MetodosExamen.Ejercicio2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean bandera= true;
        GestorTaller gestorTaller = new GestorTaller();
        while (bandera){

            System.out.println("--MENÚ INTERACTIVO--");
            System.out.println("1. Registrar Vehiculo");
            System.out.println("2. Salir");
            int opcion = sc.nextInt();
            switch (opcion){
                case 1:
                    try {
                        System.out.println("Dime la matricula del coche");
                        String matricula = sc.next();
                        System.out.println("Dime el modelo del coche");
                        String modelo = sc.next();

                        Vehiculo vehiculo = new Vehiculo(matricula, modelo);
                        gestorTaller.entregarVehiculo(matricula);


                    }catch (VehiculoNoEncontradoException e){
                        System.out.println("Vehiculo no existe");
                    }

                case 2:
                    System.out.println("Saliendo del programa");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        }
    }
}
