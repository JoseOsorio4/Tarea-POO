package Encapsulacion;

public class Producto {

    private int    codigo;
    private String nombre;
    private double precio;

    // Constructor vacío
    public Producto() {
    }

    // Constructor con parámetros
    public Producto(int codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    // Getters
    public int    getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }

    // Setters
    public void setCodigo(int codigo)    { this.codigo = codigo; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setPrecio(double precio) { this.precio = precio; }

    // Método aplicar descuento
    public void aplicarDescuento(double porcentaje) {
        double descuento = precio * (porcentaje / 100);
        precio -= descuento;
        System.out.println("  Descuento del " + porcentaje + "% aplicado a \"" + nombre + "\"");
        System.out.println("  Precio final  : Q" + String.format("%.2f", precio));
    }

    // Método mostrar
    public void mostrar() {
        System.out.println("  Código  : " + codigo);
        System.out.println("  Nombre  : " + nombre);
        System.out.println("  Precio  : Q" + String.format("%.2f", precio));
    }
}