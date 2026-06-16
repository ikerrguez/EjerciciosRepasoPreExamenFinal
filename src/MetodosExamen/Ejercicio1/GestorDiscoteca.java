package MetodosExamen.Ejercicio1;

import java.util.ArrayList;

public class GestorDiscoteca {
    private static final int AFORO_MAX = 5;
    private static ArrayList<Cliente> clientes= new ArrayList<>();

    public static void admitirCliente (Cliente c) throws AforoCompletoException {
            if (clientes.size()>=AFORO_MAX){
                throw new AforoCompletoException("Aforo completo");
            }
            clientes.add(c);
        }

    }

