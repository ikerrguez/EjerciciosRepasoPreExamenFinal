package MetodosExamen.Ejercicio3;

import java.util.ArrayList;

public class GestorStreaming {
    private static ArrayList<CanalStream> listaCanales= new ArrayList();

    public static void agregarCanalStream(CanalStream c){
        listaCanales.add(c);
    }

    public static void limpiarCanalesInactivos(int seguidoresMinimos){
        int tamanhoAntes= listaCanales.size();
        listaCanales.removeIf(c-> c.getSeguidores() <= seguidoresMinimos);
        if (listaCanales.size()==tamanhoAntes){
            throw new NingunCanalBorradoException("Ningun canal tiene menos de " + seguidoresMinimos + " seguidores");
        }

    }
}
