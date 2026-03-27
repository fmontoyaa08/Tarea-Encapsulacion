package Encapsulacion;

public class Rectangulo {
	private int base;
	private int altura;
	
	//Constructor
	public Rectangulo(int base, int altura) {
		this.base = base;
		this.altura = altura;
	}
	//Metodo para calcular el aréa
	public int area() {
		return base*altura;
	}
	//Metodo para calcular el perimetro
	public int perimetro() {
		return 2*(base+altura);
	}

}
