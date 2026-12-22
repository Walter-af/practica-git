package practica_git;

public class Estudiante {

    String nombre;
    String apellido;
    String carrera;
    int cedula;

    Estudiante() {

    }

    Estudiante(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }

    Estudiante(String n, String a, int c) {
        this.nombre = n;
        this.apellido = a;
        this.cedula = c;
    }

    public void imprimirCedula() {
        System.out.println("Su cedula: " + cedula);
    }

    public void imprimir() {
        System.out.println("El nombre: " + nombre
                + " ,su apellido: " + apellido
                + " ,su cedula: " + cedula
                + " ,su carrera: " + carrera);
    }
}