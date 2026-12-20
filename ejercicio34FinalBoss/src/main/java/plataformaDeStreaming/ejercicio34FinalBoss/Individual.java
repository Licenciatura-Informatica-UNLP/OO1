package plataformaDeStreaming.ejercicio34FinalBoss;

public class Individual extends Plan{
	private int minContratados;
	
	public Individual(int minContratados) {
		super(1);
		this.minContratados = minContratados;
	}
	
	public double calcularPrecioBase() {
		return 20 * minContratados;
	}
	
	public double calcularPenalizacion(int IPs,int antiguedad) {
		double total = 0;
		if(this.IPlimite < IPs) {
			total += (IPs - this.IPlimite) * 300;
		}
		return total;
	}
}
