package alquilerDePropiedades.ejercicio22;

public class PoliticaFlexible implements IPolitica{
	public double calcularMonto(Reserva r) {
		return r.getPrecio();
	}
}
