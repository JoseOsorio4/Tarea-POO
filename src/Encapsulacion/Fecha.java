package Encapsulacion;

public class Fecha {

    private int dia;
    private int mes;
    private int anio;

    // Constructor vacío
    public Fecha() {
    }

    // Constructor con parámetros
    public Fecha(int dia, int mes, int anio) {
        this.dia  = dia;
        this.mes  = mes;
        this.anio = anio;
    }

    // Getters
    public int getDia()  { return dia; }
    public int getMes()  { return mes; }
    public int getAnio() { return anio; }

    // Setters
    public void setDia(int dia)   { this.dia  = dia; }
    public void setMes(int mes)   { this.mes  = mes; }
    public void setAnio(int anio) { this.anio = anio; }

    // Método esValida
    public boolean esValida() {
        return (dia >= 1 && dia <= 31) && (mes >= 1 && mes <= 12);
    }

    // Método mostrar
    public void mostrar() {
        System.out.println("  Fecha   : " + String.format("%02d/%02d/%04d", dia, mes, anio)
                + "  →  " + (esValida() ? "VÁLIDA" : "INVÁLIDA"));
    }
}