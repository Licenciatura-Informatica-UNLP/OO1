package ejercicio6.figurasYCuerpos;

public class Cuerpo3D {
	private figura cara;
	private double altura;
	
	public void setAltura(double altura) {
		this.altura = altura;
	}
	public double getAltura() {
		return altura;
	}
	public void setCaraBasal(figura cara) {
		this.cara = cara;
	}
	public double getVolumen() {
		return cara.getArea() * altura;
	}
	public double getSuperficieExterior() {
		return 2.0* cara.getArea() + (cara.getPerimetro() *altura);
		
	}
}
