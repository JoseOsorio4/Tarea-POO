package Encapsulacion;

public class Libro {

    private String titulo;
    private String autor;
    private int    paginas;

    // Constructor vacío
    public Libro() {
    }

    // Constructor con parámetros
    public Libro(String titulo, String autor, int paginas) {
        this.titulo  = titulo;
        this.autor   = autor;
        this.paginas = paginas;
    }

    // Getters
    public String getTitulo()  { return titulo; }
    public String getAutor()   { return autor; }
    public int    getPaginas() { return paginas; }

    // Setters
    public void setTitulo(String titulo)   { this.titulo  = titulo; }
    public void setAutor(String autor)     { this.autor   = autor; }
    public void setPaginas(int paginas)    { this.paginas = paginas; }

    // Método esLargo
    public boolean esLargo() {
        return paginas > 300;
    }

    // Método mostrar
    public void mostrar() {
        System.out.println("  Título  : " + titulo);
        System.out.println("  Autor   : " + autor);
        System.out.println("  Páginas : " + paginas
                + "  →  " + (esLargo() ? "ES largo (> 300 págs.)" : "NO es largo (≤ 300 págs.)"));
    }
}