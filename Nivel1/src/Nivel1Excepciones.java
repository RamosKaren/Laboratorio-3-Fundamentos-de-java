import java.util.Scanner;

public class Nivel1Excepciones {
    public static void main(String[] args) {
        // Aquí puedes dejar vacío el main principal
    }
}
//Ejercicio1
class Ejercicio1 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("** División entre 0 **");

        System.out.print("Ingrese el primer número: ");
        int numero1 = entrada.nextInt();

        System.out.print("Ingrese el segundo número: ");
        int numero2 = entrada.nextInt();

        try {

            int resultado = numero1 / numero2;

            System.out.println("El resultado de la división es: " + resultado);

        } catch (ArithmeticException error) {

            System.out.println("No se puede dividir entre 0");

        }
    }
}
//Ejercicio2
class Ejercicio2 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("** Validar entrada numérica **");

        try {

            System.out.print("Ingrese un número: ");
            int numero = entrada.nextInt();

            System.out.println("El número ingresado es: " + numero);

        } catch (Exception error) {

            System.out.println("Error: El valor debe ser numérico.");

        }
    }
}
//Ejercicio3
class Ejercicio3{
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("**Convertir texto a número**");
        System.out.println("Ingrese un número: ");
        String texto = entrada.nextLine();

        try{
            int numero = Integer.parseInt(texto);
            System.out.println("El número convertido es:" + numero);

        } catch (NumberFormatException error){
            System.out.println("Error, no es posible convertir el número a texto.");
        }
    }
}
