package volumenYSuperficies.Ejercicio16;

public class Cilindro extends Pieza{
	double radio;
	double h;
	public Cilindro(double radio,double h,String color,String material) {
		super(color,material);
		this.radio = radio;
		this.h = h;
	}
	public double calcularVolumen() {
		return Math.PI * Math.pow(radio, 2) * h;
	}
	
	public double calcularSuperficie() {
		return Math.PI * 2 * radio *h + 2 * Math.PI * Math.pow(radio, 2);
	}
}
