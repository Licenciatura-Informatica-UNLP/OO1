package ejercicio6.figurasYCuerpos;

public class Circulo implements figura {
	private double radio;
	public double getDiametro() {
		return radio * 2;
	}
	public void setDiametro(double diametro) {
		radio = diametro /2;
	}
	public double getRadio() {
		return radio;
	}
	public void setRadio(double radio) {
		this.radio = radio;
	}
	public double getPerimetro() {
		return this.getDiametro() * Math.PI;
	}
	public double getArea() {
		return Math.PI *(radio*radio);
	}
}
