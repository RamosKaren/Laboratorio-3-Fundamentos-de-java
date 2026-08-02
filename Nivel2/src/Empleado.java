public class Empleado {

    private String nombre;
    private double salario;

    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        setSalario(salario);
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if (salario > 0) {
            this.salario = salario;
        } else {
            System.out.println("El salario no puede ser negativo.");
            this.salario = 0;
        }
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Salario: Q" + salario);
    }

    public static void main(String[] args) {
        Empleado empleado = new Empleado("Sofia", 4500);
        empleado.mostrarDatos();
    }
}
