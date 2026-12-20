package serviciosTuristicos.Ejercicio35;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Estadia extends Servicio {
	  private String destino;
	  private double costoPorDia;
	  private int cantidadPersonas;  

	  public Estadia(String destino, double costoPorDia, LocalDate fechaInicio, LocalDate fechaFin, int cantidadPersonas){// asigna cada parámetro a la variable de instancia }
		 this.destino = destino;
		 this.costoPorDia = costoPorDia;
		 this.cantidadPersonas = cantidadPersonas;
		 this.fechaFin = fechaFin;
		 this.fechaIni = fechaInicio;
	  }
	  public double calcularCosto(long dias) {
		  return dias * costoPorDia * cantidadPersonas;
	} 
	  
	  
}

