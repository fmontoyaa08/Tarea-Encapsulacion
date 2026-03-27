package Encapsulacion;

public class Producto {
    // Atributos privados
    private int codigo;
    private String nombre;
    private double precio;

    // Constructor para inicializar el producto
    public Producto(int codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    // Método para aplicar un descuento (modifica el precio actual)
    public void aplicarDescuento(double porcentaje) {
        double descuento = this.precio * (porcentaje / 100);
        this.precio = this.precio - descuento;
    }

    // Método para imprimir los datos en la consola
    public void mostrarProducto() {
        System.out.println("Código: " + codigo + " | Producto: " + nombre + " | Precio Final: Q" + precio);
    }
}