package EjercicioHospital;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestionHospital g = new GestionHospital();
        while (true) {
            MostraMenu();
            int opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    try {
                        g.contratarMedico();
                    } catch (PresupuestoSanitarioExcedidoException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                case 2:
                    try {
                        g.contratarEnfermero();
                    } catch (PresupuestoSanitarioExcedidoException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                case 3:
                    try {
                        g.darDeBaja();

                    } catch (SanitarioNoEncontradoException e) {
                        throw new RuntimeException(e);
                    }
            }

        }
    }

    public static void MostraMenu(){
        System.out.println("MENU INTERACTIVO");
        System.out.println("Elige una opcion que desea mostrar");
        System.out.println("1. Contratar médico");
        System.out.println("2. Contratar enfermero");
        System.out.println("3. Dar de baja sanitaria");
        System.out.println("4. Mostrar nóminas");
        System.out.println("5. Salir");
    }
}

