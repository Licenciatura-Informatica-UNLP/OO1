package serviciosTuristicos.Ejercicio35;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class AlquilerAuto extends Servicio {
	  private double costoPorKm, kilometrosRecorridos, costoDiarioSeguro;
	  private String tipoVehiculo;   

	  public AlquilerAuto(double costoPorKm, double kilometrosRecorridos, LocalDate fechaInicio, LocalDate fechaFin, String tipoVehiculo, double costoDiarioSeguro) {
		  this.costoPorKm = costoPorKm;
		  this.kilometrosRecorridos = kilometrosRecorridos;
		  this.costoDiarioSeguro = costoDiarioSeguro;
		  this.fechaIni = fechaInicio;
		  this.fechaFin = fechaFin;
		  this.tipoVehiculo = tipoVehiculo;
	  }
	  public double calcularCosto(long dias) {
		  return (costoPorKm * kilometrosRecorridos) + (costoDiarioSeguro * dias);
	} 
}
