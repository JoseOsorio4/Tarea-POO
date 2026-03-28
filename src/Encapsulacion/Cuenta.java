package Encapsulacion;

public class Cuenta {

    private String titular;
    private double saldo;

    // Constructor vacío
    public Cuenta() {
    }

    // Constructor con parámetros
    public Cuenta(String titular, double saldo) {
        this.titular = titular;
        this.saldo   = saldo;
    }

    // Getters
    public String getTitular() { return titular; }
    public double getSaldo()   { return saldo; }

    // Setters
    public void setTitular(String titular) { this.titular = titular; }
    public void setSaldo(double saldo)     { this.saldo   = saldo; }

    // Métodos
    public void depositar(double monto) {
        saldo += monto;
        System.out.println("  Depósito de Q" + String.format("%.2f", monto)
                + "  →  Saldo actual: Q" + String.format("%.2f", saldo));
    }

    public void retirar(double monto) {
        if (monto > saldo) {
            System.out.println("  Retiro de Q" + String.format("%.2f", monto)
                    + " rechazado: fondos insuficientes (saldo: Q"
                    + String.format("%.2f", saldo) + ")");
        } else {
            saldo -= monto;
            System.out.println("  Retiro de Q" + String.format("%.2f", monto)
                    + "    →  Saldo actual: Q" + String.format("%.2f", saldo));
        }
    }

    public void mostrarSaldo() {
        System.out.println("  Titular : " + titular);
        System.out.println("  Saldo   : Q" + String.format("%.2f", saldo));
    }
}