package EjercicioHospital;

import java.util.ArrayList;
import java.util.Scanner;

public class GestionHospital {

    private static final double PRESPUESTO_MAXIMO=120000;
    public static ArrayList<PersonalSanitario> sanitarios= new ArrayList();

    public void contratarMedico() throws PresupuestoSanitarioExcedidoException{
        Scanner sc = new Scanner(System.in);

        System.out.println("Dime tu nombre");
        String nombreMedico = sc.nextLine();

        System.out.println("Dime tu sueldo base");
        int sueldoBaseMedico = sc.nextInt();
        sc.nextLine();

        System.out.println("Dime tu especialidad");
        String especialidadMedico = sc.nextLine();

        double totalSueldoAcumulado=0;
        for (PersonalSanitario ps : sanitarios) {
            totalSueldoAcumulado+= ps.getSueldoBase();
        }
        if (totalSueldoAcumulado+sueldoBaseMedico>PRESPUESTO_MAXIMO){
            throw new PresupuestoSanitarioExcedidoException("Te pasas de guita");
        }
        Medico medico= new Medico(nombreMedico,sueldoBaseMedico,Especialidad.valueOf(especialidadMedico));
        sanitarios.add(medico);
        System.out.println("Médico añadido correctamente");
    }

    public void contratarEnfermero() throws PresupuestoSanitarioExcedidoException{
        Scanner sc = new Scanner(System.in);

        System.out.println("Dime tu nombre");
        String nombreEnfermero = sc.nextLine();

        System.out.println("Dime tu sueldo base");
        int sueldoBaseEnfermero = sc.nextInt();
        sc.nextLine();

        System.out.println("Dime tu turno");
        String turnoEnfermero = sc.nextLine();

        double totalSueldoAcumulado=0;
        for (PersonalSanitario ps : sanitarios) {
            totalSueldoAcumulado+= ps.getSueldoBase();
        }
        if (totalSueldoAcumulado+sueldoBaseEnfermero>PRESPUESTO_MAXIMO){
            throw new PresupuestoSanitarioExcedidoException("Te pasas de guita");
        }
        Enfermero enfermero = new Enfermero(nombreEnfermero,sueldoBaseEnfermero,turnoEnfermero);
        sanitarios.add(enfermero);
        System.out.println("Enfermero añadido correctamente");
    }

    public void darDeBaja() throws SanitarioNoEncontradoException{
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime tu nombre");
        String nombrSanitario = sc.nextLine();

        for (PersonalSanitario ps : sanitarios) {
            if (sanitarios.isEmpty()||sanitarios == null){
                throw new SanitarioNoEncontradoException("ERROR");
            }
        }
    }
}
