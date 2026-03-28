package Encapsulacion;

public class Rectangulo {

    private double base;
    private double altura;

    // Constructor vacío
    public Rectangulo() {
    }

    // Constructor con parámetros
    public Rectangulo(double base, double altura) {
        this.base   = base;
        this.altura = altura;
    }

    // Getters
    public double getBase()   { return base; }
    public double getAltura() { return altura; }

    // Setters
    public void setBase(double base)     { this.base   = base; }
    public void setAltura(double altura) { this.altura = altura; }

    // Métodos
    public double area() {
        return base * altura;
    }

    public double perimetro() {
        return 2 * (base + altura);
    }
}