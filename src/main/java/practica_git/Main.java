package practica_git;

public class Main {

    public static void main(String[] args) {

        Estudiante a1 = new Estudiante();
        a1.nombre = "Mario";
        a1.apellido = "Palma";
        a1.cedula = 12345;
        a1.cedula = 12345;
        a1.carrera = "Ingenieria en Software";
        a1.imprimir();

        Estudiante a2 = new Estudiante();
        a2.nombre = "Juan";
        a2.apellido = "Torres";
        a2.cedula = 89876;
        a2.cedula = 12345;
        a2.carrera = "TIC";
        a2.imprimir();

        Estudiante a3 = new Estudiante();
        a3.nombre = "Luka";
        a3.apellido = "Clavijo";
        a3.cedula = 54543;
        a3.carrera = "Telematica";
        a3.imprimir();
        
        Estudiante a4 = new Estudiante();
        a4.nombre = "Walter";
        a4.apellido = "Ganchozo";
        a4.cedula = 8505249;
        a4.carrera = "Telematica";
        a4.imprimir();
    }
}