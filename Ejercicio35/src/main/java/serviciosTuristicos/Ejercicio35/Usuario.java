package serviciosTuristicos.Ejercicio35;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
	  private String nombre;
	  private List<Servicio> listaServicios;

	  public Usuario(String nombre) {
		  this.nombre = nombre;
		  this.listaServicios = new ArrayList<>();
	  }
	  public void agregarServicio(Servicio s) {
		  listaServicios.add(s);
	  }
	  public double calcularGastoTotal() {
		  double total = this.listaServicios.stream()	
				  .mapToDouble(s -> s.calcularCosto())
				  .sum();
		  return total;
	  } 
}

