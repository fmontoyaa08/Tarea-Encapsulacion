package Encapsulacion;

public class Libro {
	private String titulo;
	private String autor;
	private int páginas;
	
	public Libro(String titulo, String autor, int paginas) {
		this.titulo = titulo;
		this.autor = autor;
		this.páginas = páginas;
	}
	//Método que retorna un bolleano(true/false)
	public boolean esLargo() {
		return páginas > 300;
	}
	public void mostrarInfo() {
		System.out.println("Libro:" + titulo +"("+ páginas +" págs)->");
	}
}
