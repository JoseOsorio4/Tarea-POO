package Encapsulacion;

public class Main {

    static void titulo(String texto) {

    }

    static void separador() {
       
    }

    public static void main(String[] args) {

        // 1. CLASE PERSONA
        titulo("1. PERSONA");

        // Usando constructor con parámetros
        Persona p1 = new Persona("	Jose", "Osorio",19);

        // Usando constructor vacío + setters
        Persona p2 = new Persona();
        p2.setNombre("briana");
        p2.setApellido("morales");
        p2.setEdad(52);

        Persona p3 = new Persona("Marcus", "Oliva", 12);

        System.out.println("\n  Persona 1 (constructor con parámetros):");
        p1.mostrar();
        separador();
        System.out.println("  Persona 2 (constructor vacío + setters):");
        p2.mostrar();
        separador();
        System.out.println("  Persona 3 (contructor con parámetros):");
        p3.mostrar();


        // 2. CLASE RECTÁNGULO
       
        titulo("2. RECTÁNGULO");

        // Constructor con parámetros
        Rectangulo r1 = new Rectangulo(8, 5);

        // Constructor vacío + setters
        Rectangulo r2 = new Rectangulo();
        r2.setBase(15);
        r2.setAltura(8);

        System.out.println("\n  Rectángulo 1  (cconstructor con parámetros)");
        System.out.println("    Base       : " + r1.getBase()
                         + "  |  Altura: " + r1.getAltura());
        System.out.println("    Área       : " + r1.area());
        System.out.println("    Perímetro  : " + r1.perimetro());
        separador();
        System.out.println("  Rectángulo 2  (constructor vacío + setters)");
        System.out.println("    Base       : " + r2.getBase()
                         + "  |  Altura: " + r2.getAltura());
        System.out.println("    Área       : " + r2.area());
        System.out.println("    Perímetro  : " + r2.perimetro());
        separador();

        if (r1.area() > r2.area()) {
            System.out.println("  Resultado: el Rectángulo 1 tiene mayor área.");
        } else if (r2.area() > r1.area()) {
            System.out.println("  Resultado: el Rectángulo 2 tiene mayor área.");
        } else {
            System.out.println("  Resultado: ambos rectángulos tienen la misma área.");
        }

        // 3. CLASE PRODUCTO
        titulo("3. PRODUCTO");

        // Constructor con parámetros
        Producto prod1 = new Producto(101, "Moto", 156000.00);

        // Constructor vacío + setters
        Producto prod2 = new Producto();
        prod2.setCodigo(102);
        prod2.setNombre("Casco Azul");
        prod2.setPrecio(650.00);

        System.out.println("\n  Producto 1 (antes del descuento):");
        prod1.mostrar();
        System.out.println();
        prod1.aplicarDescuento(10);
        separador();
        System.out.println("  Producto 2 (antes del descuento):");
        prod2.mostrar();
        System.out.println();
        prod2.aplicarDescuento(25);

        // 4. CLASE CUENTA
        titulo("4. CUENTA BANCARIA");

        // Constructor vacío + setters
        Cuenta cuenta = new Cuenta();
        cuenta.setTitular("Jose Osorio");
        cuenta.setSaldo(2000.00);

        System.out.println("\n  Saldo inicial:");
        cuenta.mostrarSaldo();
        System.out.println();

        cuenta.depositar(600.00);
        cuenta.retirar(200.00);
        cuenta.retirar(2000.00);   // debe rechazarse
        cuenta.depositar(150.00);

        separador();
        System.out.println("  Saldo final:");
        cuenta.mostrarSaldo();

        // 5. CLASE LIBRO
        titulo("5. LIBRO");

        // Constructor con parámetros
        Libro libro1 = new Libro("El Señor Presidente ", "Miguel Angel Asturias", 432 );

        // Constructor vacío + setters
        Libro libro2 = new Libro();
        libro2.setTitulo("Popol Wuj (Popol Vuh) ");
        libro2.setAutor("Anonimo");
        libro2.setPaginas(192 );

        Libro libro3 = new Libro("La Calle Donde Tú Vives", " Héctor Gaitán", 230 );

        System.out.println();
        libro1.mostrar();
        separador();
        libro2.mostrar();
        separador();
        libro3.mostrar();

        // 6. CLASE CALCULADORA
        titulo("6. CALCULADORA");

        // Constructor vacío (Calculadora no necesita atributos)
        Calculadora calc = new Calculadora();
        double a = 32, b = 9, c = 2;

        System.out.println("\n  Operandos: a = " + a + "  |  b = " + b);
        System.out.println("  Suma            : " + calc.sumar(a, b));
        System.out.println("  Resta           : " + calc.restar(a, b));
        System.out.println("  Multiplicación  : " + calc.multiplicar(a, b));
        System.out.println("  División (a/b)  : " + calc.dividir(a, b));
        separador();
        System.out.println("  División (a/" + (int) c + ")  : " + calc.dividir(a, c));

        // 7. CLASE FECHA
        titulo("7. FECHA");

        // Constructor con parámetros
        Fecha fecha1 = new Fecha(12, 9, 2006);

        // Constructor vacío + setters
        Fecha fecha2 = new Fecha();
        fecha2.setDia(23);
        fecha2.setMes(9);
        fecha2.setAnio(2006);

        Fecha fecha3 = new Fecha(12, 12, 2026);

        System.out.println();
        fecha1.mostrar();
        fecha2.mostrar();
        fecha3.mostrar();

        
    }
}