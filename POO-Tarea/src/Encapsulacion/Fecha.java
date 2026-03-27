package Encapsulacion;

public class Fecha {
    private int dia;
    private int mes;
    private int anio;

    public Fecha(int dia, int mes, int anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    // Método de validación básica
    public boolean esValida() {
        boolean diaCorrecto = (dia >= 1 && dia <= 31);
        boolean mesCorrecto = (mes >= 1 && mes <= 12);
        return diaCorrecto && mesCorrecto;
    }

    public void mostrarFecha() {
        System.out.println("Fecha: " + dia + "/" + mes + "/" + anio);
    }
}