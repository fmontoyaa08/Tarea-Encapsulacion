package Encapsulacion;

public class Main {

    public static void main(String[] args) {
        // Ejecución de todos los ejercicios en orden
        ejercicio1();
        ejercicio2();
        ejercicio3();
        ejercicio4();
        ejercicio5();
        ejercicio6();
        ejercicio7();
    }

    public static void ejercicio1() {
        System.out.println("========= EJERCICIO 1: PERSONAS =========");
        Persona p1 = new Persona("Fatima", "Montoya", 25);
        Persona p2 = new Persona("David", "Garcia", 20);
        Persona p3 = new Persona("Andrea", "Barrera", 23);

        p1.mostrar();
        p2.mostrar();
        p3.mostrar();
    }

    // 2️ CLASE RECTÁNGULO
    public static void ejercicio2() {
        System.out.println("========== EJERCICIO 2: RECTÁNGULO ==========");
        Rectangulo r1 = new Rectangulo(10, 5);
        Rectangulo r2 = new Rectangulo(8, 7);
        System.out.println("Área R1: " + r1.area());
        System.out.println("Área R2: " + r2.area());
        if (r1.area() > r2.area()) {
            System.out.println("El Rectángulo 1 es mayor.");
        } else {
            System.out.println("El Rectángulo 2 es mayor.");
        }
        System.out.println();
    }

    // 3️ CLASE PRODUCTO
    public static void ejercicio3() {
        System.out.println("========== EJERCICIO 3: PRODUCTO ==========");
        Producto prod1 = new Producto(101, "Laptop", 8000.0);
        Producto prod2 = new Producto(102, "Celular", 3500.0);
        prod1.aplicarDescuento(10);
        prod2.aplicarDescuento(15);
        prod1.mostrarProducto();
        prod2.mostrarProducto();
        System.out.println();
    }

    // 4️ CLASE CUENTA
    public static void ejercicio4() {
        System.out.println("========== EJERCICIO 4: CUENTA ==========");
        Cuenta miCuenta = new Cuenta("Fátima Montoya", 500.0);
        miCuenta.depositar(200.0);
        miCuenta.retirar(100.0);
        miCuenta.mostrarSaldo();
        System.out.println();
    }

    // 5️ CLASE LIBRO
    public static void ejercicio5() {
        System.out.println("========== EJERCICIO 5: LIBRO ==========");
        Libro l1 = new Libro("Cálculo I", "Stewart", 800);
        Libro l2 = new Libro("Java Básico", "Deitel", 250);
        System.out.print(l1.esLargo() ? "Libro 1 es largo\n" : "Libro 1 es corto\n");
        System.out.print(l2.esLargo() ? "Libro 2 es largo\n" : "Libro 2 es corto\n");
        System.out.println();
    }

    // 6️ CLASE CALCULADORA
    public static void ejercicio6() {
        System.out.println("========== EJERCICIO 6: CALCULADORA ==========");
        Calculadora calc = new Calculadora();
        System.out.println("Suma 10+5: " + calc.sumar(10, 5));
        System.out.println("Multiplicación 10*5: " + calc.multiplicar(10, 5));
        System.out.print("Intento división por cero: ");
        calc.dividir(10, 0);
        System.out.println();
    }

    // 7️ CLASE FECHA
    public static void ejercicio7() {
        System.out.println("========== EJERCICIO 7: FECHA ==========");
        Fecha f1 = new Fecha(25, 05, 2026);
        Fecha f2 = new Fecha(40, 15, 2023);
        System.out.print("Fecha 1: "); f1.mostrarFecha();
        System.out.println("¿Es válida?: " + (f1.esValida() ? "SÍ" : "NO"));
        System.out.print("Fecha 2: "); f2.mostrarFecha();
        System.out.println("¿Es válida?: " + (f2.esValida() ? "SÍ" : "NO"));
        System.out.println();
    }
}