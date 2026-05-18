public class Estudiante {

    String nombre;
    int matricula;
    double nota;

    public Estudiante(String nombre, int matricula, double nota) {

        this.nombre = nombre;
        this.matricula = matricula;
        this.nota = nota;
    }

    public void mostrarDatos() {

        System.out.println("Nombre: " + nombre);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nota: " + nota);
    }
}