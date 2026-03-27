package Encapsulacion;

public class Cuenta {
    private String titular;
    private double saldo;

    // Constructor: Para crear la cuenta con un nombre y un dinero inicial
    public Cuenta(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    // Método para meter dinero
    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println("Depósito de Q" + monto + " realizado.");
        }
    }

    // Método para sacar dinero (Valida que no quede en negativo)
    public void retirar(double monto) {
        if (monto <= saldo) {
            this.saldo -= monto;
            System.out.println("Retiro de Q" + monto + " realizado.");
        } else {
            System.out.println("Error: No tienes suficiente saldo para retirar Q" + monto);
        }
    }

    // Método para ver cuánto dinero hay al final
    public void mostrarSaldo() {
        System.out.println("Titular: " + titular + " | Saldo actual: Q" + saldo);
    }
}