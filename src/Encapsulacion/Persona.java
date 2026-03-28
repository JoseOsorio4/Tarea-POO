package Encapsulacion;

public class Persona {

	  private String nombre;
	    private String apellido;
	    private int edad;

	    // Constructor vacío
	    public Persona() {
	    }

	    // Constructor con parámetros
	    public Persona(String nombre, String apellido, int edad) {
	        this.nombre   = nombre;
	        this.apellido = apellido;
	        this.edad     = edad;
	    }

	    // Getters
	    public String getNombre()   { return nombre; }
	    public String getApellido() { return apellido; }
	    public int    getEdad()     { return edad; }

	    // Setters
	    public void setNombre(String nombre)     { this.nombre   = nombre; }
	    public void setApellido(String apellido) { this.apellido = apellido; }
	    public void setEdad(int edad)            { this.edad     = edad; }

	    // Método mostrar
	    public void mostrar() {
	        System.out.println("  Nombre  : " + nombre + " " + apellido);
	        System.out.println("  Edad    : " + edad + " años");
	    }
	}
