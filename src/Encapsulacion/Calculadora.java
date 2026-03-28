package Encapsulacion;

public class Calculadora {

    // Constructor vacío
    public Calculadora() {
    }

    // Métodos de operación
    public double sumar(double a, double b)       { return a + b; }
    public double restar(double a, double b)      { return a - b; }
    public double multiplicar(double a, double b) { return a * b; }

    public String dividir(double a, double b) {
        if (b == 0) {
            return "Error: división entre cero no permitida";
        }
        return String.format("%.2f", a / b);
    }
}