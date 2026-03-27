package Encapsulacion;

public class Calculadora {
	//Metodos con retorno de valor
	
	public double sumar(double a, double b) {
		return a + b;
	}
	public double restar(double a, double b) {
		return a-b;
	}
	public double multiplicar(double a, double b) {
		return a*b;
	}
	//Validacion de division entre cero
	public double dividir(double a, double b) {
		if(b == 0) {
			System.out.println("Error: No se puede dividir entre cero.");
			return 0;
		}
		return a/b;
	}
	
	}