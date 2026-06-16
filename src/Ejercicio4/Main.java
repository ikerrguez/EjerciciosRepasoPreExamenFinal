package Ejercicio4;

import Ejercicio4.AlmacenamientoLlenoExcepcion;
import Ejercicio4.RecursoNoEncontradoExcepcion;

import java.util.Scanner;


public class Main {


    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);

        GestorBiblioteca gestor = new GestorBiblioteca();


        while(true){


            System.out.println("\n--- BIBLIOTECA ---");
            System.out.println("1. Añadir Libro");
            System.out.println("2. Añadir Revista");
            System.out.println("3. Añadir Documento Digital");
            System.out.println("4. Eliminar recurso");
            System.out.println("5. Mostrar recursos");
            System.out.println("6. Calcular retrasos");
            System.out.println("7. Salir");


            System.out.print("Opción: ");
            int opcion = sc.nextInt();
            sc.nextLine();



            try{


                switch(opcion){


                    case 1:

                        System.out.print("Titulo: ");
                        String titulo = sc.nextLine();


                        System.out.print("Codigo: ");
                        int codigo = sc.nextInt();
                        sc.nextLine();


                        System.out.print("Autor: ");
                        String autor = sc.nextLine();



                        Libro libro = new Libro(
                                titulo,
                                codigo,
                                autor
                        );


                        gestor.anhadirRecurso(libro);


                        System.out.println("Libro añadido");

                        break;






                    case 2:


                        System.out.print("Titulo: ");
                        titulo = sc.nextLine();


                        System.out.print("Codigo: ");
                        codigo = sc.nextInt();


                        System.out.print("Numero edicion: ");
                        int edicion = sc.nextInt();
                        sc.nextLine();



                        Revista revista = new Revista(
                                titulo,
                                codigo,
                                edicion
                        );


                        gestor.anhadirRecurso(revista);


                        System.out.println("Revista añadida");


                        break;








                    case 3:


                        System.out.print("Titulo: ");
                        titulo = sc.nextLine();


                        System.out.print("Codigo: ");
                        codigo = sc.nextInt();
                        sc.nextLine();


                        System.out.print("Formato: ");
                        String formato = sc.nextLine();



                        DocumentoDigital doc =
                                new DocumentoDigital(
                                        titulo,
                                        codigo,
                                        formato
                                );



                        gestor.anhadirRecurso(doc);



                        System.out.println("Documento añadido");


                        break;







                    case 4:


                        System.out.print("Codigo a eliminar: ");

                        codigo = sc.nextInt();


                        gestor.eliminarRecurso(codigo);


                        System.out.println("Eliminado");


                        break;







                    case 5:


                        gestor.mostrarRecursos();


                        break;







                    case 6:


                        System.out.print("Dias de retraso: ");

                        int dias = sc.nextInt();



                        double dinero =
                                gestor.calcularDiasRetraso(dias);



                        System.out.println(
                                "Coste total: "
                                        + dinero
                                        +"€"
                        );


                        break;







                    case 7:


                        System.out.println("Saliendo...");

                        return;






                    default:

                        System.out.println("Opcion incorrecta");

                }



            }catch(AlmacenamientoLlenoExcepcion e){


                System.out.println(
                        "ERROR: "
                                + e.getMessage()
                );


            }catch(RecursoNoEncontradoExcepcion e){


                System.out.println(
                        "ERROR: "
                                + e.getMessage()
                );


            }



        }


    }

}