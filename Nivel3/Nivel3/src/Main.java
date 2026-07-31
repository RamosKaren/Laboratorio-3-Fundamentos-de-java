class Animal {
    void sonido() {
        System.out.println("El animal hará un sonido.");
    }
}

class Perro extends Animal {
    @Override
    void sonido() {
        System.out.println("El perro hace: ¡Guau, guau!");
    }
}

public class Main {

    public static void main(String[] args) {

        Perro miPerro = new Perro();
        miPerro.sonido();
    }
}
