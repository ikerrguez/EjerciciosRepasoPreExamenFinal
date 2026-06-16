package Metodos;

public class MetodosSencillos {
    public void saludar(String nombre) {
        System.out.println("Hola " + nombre);
    }

    public int sumar (int a, int b){
        return a+b;
    }

    public boolean esMayorDeEdad(int edad) {
        if (edad > 18) {
            return true;
        } else {
            return false;
        }
    }
}
