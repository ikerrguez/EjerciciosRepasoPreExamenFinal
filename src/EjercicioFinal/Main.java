package EjercicioFinal;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean bandera = true;
        while(bandera){
            System.out.println("--MENÚ INTERACTIVO--");
            System.out.println("Ingrese una de estas opciones");
            System.out.println("1. Ingresar perro");
            System.out.println("2. Ingresar loro");
            System.out.println("3. Dar de alta animal");
            System.out.println("4. Ver la factura");
            System.out.println("5. Salir");
            int opcion = sc.nextInt();
            sc.nextLine();
            switch(opcion){
                case 1:
                    try {
                        System.out.println("Dime el nombre del perro");
                        String nombre = sc.nextLine();
                        System.out.println("Dime el peso del perro");
                        double peso = sc.nextDouble();
                        sc.nextLine();
                        Perro perro = new Perro(nombre,peso);
                        GestorHospital.ingresarAnimal(perro);
                        System.out.println("Perro ingresado con éxito");
                    }catch (Exception e){
                        System.out.println("Error en el ingreso " + e.getMessage());
                    }
                    break;
                    case 2:
                        try {
                        System.out.println("Dime el nombre del loro");
                        String nombreLoro = sc.nextLine();
                        System.out.println("Dime el peso del loro");
                        double pesoLoro = sc.nextDouble();
                        sc.nextLine();
                        Loro loro = new Loro(nombreLoro, pesoLoro);
                        GestorHospital.ingresarAnimal(loro);
                        System.out.println("Loro ingresado con éxito.");
                        }catch (Exception e){
                            System.out.println("Error en el ingreso " + e.getMessage());
                        }
                        break;
                        case 3:
                            try {
                            System.out.println("Dime el nombre del animal que quieres que abandone la clínca");
                            String nombreAnimal = sc.nextLine();
                            GestorHospital.darDeAlta(nombreAnimal);
                            System.out.println("El animal se va a su kel");
                            }catch (IllegalArgumentException e){
                                System.out.println("ERROR de alta" + e.getMessage());
                            }
                            break;
                            case 4:
                                System.out.println("Dime el numero de dias globales");
                                int diasG = sc.nextInt();
                                sc.nextLine();
                                GestorHospital.mostrarTratamientos(diasG);
                                break;
                                case 5:
                                    System.out.println("Saliendo del programa");
                                    bandera = false;
                                    break;
                                    default:
                                        System.out.println("Opción no válida");
            }





        }
    }
}
