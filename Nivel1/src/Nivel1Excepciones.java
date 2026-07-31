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
//Ejercicio4
        } catch (NumberFormatException error){
            System.out.println("Error, no es posible convertir el número a texto.Vuelvalo a intentar. ");
        
//Ejercicio5
    }finally{
        System.out.println("El programa ha finalizado. ");
    }
    }
} 

//Ejercicio 6, 7 y8
class Ejercicio6{
    public static void main (String [] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("**Validar si el número es positivo**");

        System.out.print("Ingresar un número positivo: ");
        int numero = entrada.nextInt();

        try{
            ValidarNumero(numero);
            System.out.println("El número: " + numero + " es positivo");

        } catch (Exception error){
            System.out.println("Error, el número no es positivo." + error.getMessage());
        }

    }
    public static void ValidarNumero(int numero) throws Exception{
        if (numero < 0){
            throw new Exception ("El número no puede ser negativo.");
        }
    }
}
//Ejercicio 9
class Ejercicio9{
    public static void main(String [] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("**Validar edad**");

            try {
                System.out.print("Ingrese su edad: ");
                int edad = entrada.nextInt();
            if (edad < 0){
                throw new Exception ("La edad no puede ser negativa. ");
            }
            System.out.println("La edad: "+ edad +" es valida");

            } catch(Exception error){
                System.out.println("Error: " + error.getMessage());
            }
        
    }
}
//Ejercicio10
class Ejercicio10 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("** Validar contraseña **");

        try {

            System.out.print("Ingrese una contraseña: ");
            String contraseña = entrada.nextLine();

            if (contraseña.length() < 8) {
                throw new Exception("La contraseña debe tener un mínimo de 8 caracteres.");
            }

            System.out.println("Contraseña válida");

        } catch (Exception error) {

            System.out.println("Error: " + error.getMessage());

        }
    }
}
//Ejercicio12
class Ejercicio12{
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("**Acceder a un arreglo**");
        int [] numeros = {10, 20, 30, 40, 50};
        try{
             System.out.print("Ingrese el índice que desea consultar: ");
            int indice = entrada.nextInt();

            System.out.println("El valor es: " + numeros[indice]);

        } catch (ArrayIndexOutOfBoundsException error) {

            System.out.println("Error, el índice ingresado está fuera del rango.");
        }
        
    }
}
//Ejercicio13
class Ejercicio13{
     public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("**Manejar múltiples excepciones**");

        int[] numeros = {10, 20, 30};

        try {

            System.out.print("Ingrese un número: ");
            int numero = entrada.nextInt();

            System.out.print("Ingrese un índice: ");
            int indice = entrada.nextInt();

            int resultado = numero / indice;

            System.out.println("Resultado: " + resultado);
            System.out.println("Valor del arreglo: " + numeros[indice]);

        } catch (ArithmeticException error) {

            System.out.println("Error: No se puede dividir entre cero.");

        } catch (ArrayIndexOutOfBoundsException error) {

            System.out.println("Error: El índice está fuera del rango.");

        } catch (Exception error) {

            System.out.println("Error: La entrada no es válida.");

        }
    }
}

//Ejercicio14
class Ejercicio14{ 
  public static void main(String[] args) {

        System.out.println("** Usar throw manualmente **");

        try {

            throw new Exception("Esta es una excepción lanzada manualmente.");

        } catch (Exception error) {

            System.out.println("Error: " + error.getMessage());

        }
    }
}
//Ejercicio 15 y 16
class Ejercicio15{
      public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("** Excepción personalizada **");

        try {

            System.out.print("Ingrese su edad: ");
            int edad = entrada.nextInt();
             validarEdad(edad);

            System.out.println("Edad válida.");

        } catch (EdadInvalidaException error) {

            System.out.println("Error personalizado: " + error.getMessage());

        }
    }

    public static void validarEdad(int edad) throws EdadInvalidaException {

        if (edad < 0) {
            throw new EdadInvalidaException("La edad no puede ser negativa.");
        }
    }
}
// Excepción personalizada
class EdadInvalidaException extends Exception {
    public EdadInvalidaException(String mensaje) {
   super(mensaje);

    }
}
//Ejercicio 17 y 18
class Ejercicio17{
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
         System.out.println("** Validar texto y usar charAt **");

        try {

            System.out.print("Ingrese un texto: ");
            String texto = entrada.nextLine();

            if (texto.isEmpty()) {
                throw new Exception("El texto no puede estar vacío.");
            }

            System.out.print("Ingrese la posición del carácter: ");
            int posicion = entrada.nextInt();
         System.out.println("El carácter es: " + texto.charAt(posicion));

        } catch (StringIndexOutOfBoundsException error) {

            System.out.println("Error, la posición está fuera del rango del texto.");

        } catch (Exception error) {

            System.out.println("Error: " + error.getMessage());

        }
    }
}
//Ejercicio 18
class Ejercicio18 { 
public static void main(String[] args){
     
 Scanner entrada = new Scanner(System.in);

        System.out.println("** División segura **");

        try {

            System.out.print("Ingrese el primer número: ");
            int numero1 = entrada.nextInt();

            System.out.print("Ingrese el segundo número: ");
            int numero2 = entrada.nextInt();

            int resultado = dividir(numero1, numero2);

            System.out.println("El resultado es: " + resultado);

        } catch (ArithmeticException error) {

            System.out.println("Error: " + error.getMessage());
        }
    }
    public static int dividir(int numero1, int numero2) {

        if (numero2 == 0) {
            throw new ArithmeticException("No se puede dividir entre cero.");
        }

        return numero1 / numero2;
    }

}
//Ejercicio19
class Ejercicio19{
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("** Validar número mayor a 100 **");

        try {

            System.out.print("Ingrese un número: ");
            int numero = entrada.nextInt();

            if (numero <= 100) {
                throw new Exception("El número es menor o igual a 100.");
            }

            System.out.println("El número es mayor a 100.");

        } catch (Exception error) {

            System.out.println("Error: " + error.getMessage());

        }
    }
}
//Ejercicio20
class Ejercicio20 {
    public static void main(String[] args) {

        System.out.println("** Simular error controlado **");

        try {

            throw new Exception("Se ha producido un error controlado.");

        } catch (Exception error) {

            System.out.println("Mensaje: " + error.getMessage());

        }
    }
}
//Ejercicio21
class Ejercicio21{
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("** Validar correo electrónico **");

        try {

            System.out.print("Ingrese su correo electrónico: ");
            String email = entrada.nextLine();

            validarEmail(email);

            System.out.println("Correo válido.");

        } catch (Exception error) {

            System.out.println("Error: " + error.getMessage());

        }
    }

    public static void validarEmail(String email) throws Exception {

        if (!email.contains("@")) {
            throw new Exception("El correo debe contener el símbolo @.");
        }

    }
}
//Ejercicio22
class Ejercicio22{
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("** Validar longitud de texto **");

        try {

            System.out.print("Ingrese un texto: ");
            String texto = entrada.nextLine();

            if (texto.length() < 5) {
                throw new Exception("El texto debe tener al menos 5 caracteres.");
            }

            System.out.println("Texto válido.");

        } catch (Exception error) {

            System.out.println("Error: " + error.getMessage());

        }
    }
}
//Ejercicio23 y 24
class Ejercicio23{
     public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("** Reintentar lectura si ocurre un error **");

        boolean valido = false;

        while (!valido) {

            try {

                System.out.print("Ingrese un número entero: ");
                int numero = entrada.nextInt();

                System.out.println("Número ingresado correctamente: " + numero);

                valido = true;

            } catch (Exception error) {

                System.out.println("Error: Debe ingresar un número entero.");
                System.out.println("Intente nuevamente.");

                entrada.nextLine();
            }
        }
    }
}
//Ejercicio25
class Ejercicio25
{
    public static void main(String[] args) {
 Scanner entrada = new Scanner(System.in);
         System.out.println("** MENÚ **");
        System.out.println("1. Saludar");
        System.out.println("2. Mostrar mensaje");
        System.out.println("3. Salir");

        try {

            System.out.print("Seleccione una opción: ");
            int opcion = entrada.nextInt();

            switch (opcion) {

                case 1:
                    System.out.println("¡Hola! Bienvenido al programa.");
                    break;

                case 2:
                    System.out.println("Este es un mensaje del sistema.");
                    break;

                case 3:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    throw new Exception("La opción seleccionada no es válida.");
            }

        } catch (Exception error) {

            System.out.println("Error: " + error.getMessage());

        }
    }
}