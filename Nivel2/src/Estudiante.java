public class Estudiante {
    private String nombre;
    private double [] notas;

    public Estudiante(String nombre, double[] notas) {
        this.nombre = nombre;
        this.notas = notas;
    }
    public double calcularPromedio() {
        double suma = 0;
        for (double nota : notas) {
            suma += nota;
        }
        return suma / notas.length;
    }
    public void mostrarResultado(){
        System.out.println("Nombre del estudiante: " + nombre);
        System.out.println("Promedio: " + calcularPromedio());
    }
    public static void main(String[] args){
        double [] notas = {100, 50, 80, 90};

        boolean notasValidas = true;

        for (double nota : notas) {
            if (nota < 0 || nota > 100) {
                notasValidas = false;
                break;
            }
        }
        if (notasValidas){
            Estudiante estudiante = new Estudiante("Sofia", notas);
            estudiante.mostrarResultado();
        } else {
            System.out.println("Las notas deben estar entre 0 y 100.");
        }

    }
}
