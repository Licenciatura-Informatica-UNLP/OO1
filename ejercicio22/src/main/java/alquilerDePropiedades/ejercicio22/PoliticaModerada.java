package alquilerDePropiedades.ejercicio22;

import java.time.LocalDate;

public class PoliticaModerada implements IPolitica {
	public double calcularMonto(Reserva r) {
		int antelacion = r.getLapso().diasHastaInicio(LocalDate.now());
		if(antelacion >= 7) 
		{
			return r.getPrecio();
		} 
		else 
		{
			if(antelacion >= 2) 
			{
				return r.getPrecio() * 0.50;
			} 
			else 
			{
				return 0;
			}
		}
	}
}
