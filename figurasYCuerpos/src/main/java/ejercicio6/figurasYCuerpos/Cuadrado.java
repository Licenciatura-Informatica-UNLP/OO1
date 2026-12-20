package ejercicio6.figurasYCuerpos;

public class Cuadrado implements figura {
	private double lado;
	
	public void setLado(double lado) {
		this.lado = lado;
	}
	public double getLado() {
		return lado;
	}
	public double getPerimetro() {
		return lado * 4;
	}
	public double getArea() {
		return lado * lado;
	}
	
}
