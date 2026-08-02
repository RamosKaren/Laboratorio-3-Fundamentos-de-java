public class Persona {
    private String nombre;
    private int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        setEdad(edad);
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad >=0){
            this.edad = edad;
        } else {
            System.out.println("La edad no puede ser negativa.");
        }
    }
   //Método para mostrar la información de la persona
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
    }
    public static void main(String[] args) {
        Persona persona = new Persona("Sofia", 20);
       ;
        persona.mostrarInformacion();
    }
}
