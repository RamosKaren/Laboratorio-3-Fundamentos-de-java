public class Cuenta {
    private double saldo;

    public Cuenta(double saldo) {
        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            System.out.println("El saldo no puede ser negativo.");
            this.saldo = 0;
        }
    }
    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Depósito exitoso. Nuevo saldo: " + saldo);
        } else {
            System.out.println("La cantidad a depositar debe ser positiva.");
        }
    }
    public void retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad;
            System.out.println("Retiro exitoso. Nuevo saldo: " + saldo);
        } else if (cantidad > saldo) {
            System.out.println("Fondos insuficientes para realizar el retiro.");
        } else {
            System.out.println("La cantidad a retirar debe ser positiva.");
        }
    }
    public static void main(String[] args) {
        Cuenta cuenta = new Cuenta(1000);
        cuenta.depositar(500);
        cuenta.retirar(200);
        cuenta.retirar(1500);
    }
}

