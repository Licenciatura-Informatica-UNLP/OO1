package volumenYSuperficies.Ejercicio16;

public class Esfera extends Pieza {
	private double radio;
	public Esfera(double radio,String material, String color) {
		super(color,material);
		this.radio = radio;
	}
	public double calcularVolumen() {
		return (4.0/3.0) * Math.PI * Math.pow(radio, 3);
	}
	public double calcularSuperficie() {
		return 4 * Math.PI * Math.pow(radio, 2);
	}
}
