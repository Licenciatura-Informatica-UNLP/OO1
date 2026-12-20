package plataformaDeStreaming.ejercicio34FinalBoss;

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Cliente {
	private String nombre; 
	private LocalDate fechaDeAlta;
	private Plan plan;
	private List<Actividad> actividades;
	
	public Cliente(LocalDate d) {
		actividades = new ArrayList<Actividad>();
		this.fechaDeAlta = d;
	}
	public void setPlan(Plan p) {
		this.plan = p;
	}
	public void setActividad(Actividad a) {
		actividades.add(a);
	}
	
	public int calcularAntiguedad() {
	//	return Period.between(fechaDeAlta, LocalDate.now()).getYears();
		return (int) ChronoUnit.YEARS.between(fechaDeAlta, LocalDate.now());
	}
	
	public double montoBase() {
		return plan.calcularPrecioBase();
	}
	
	public double montoActividades(DateLapse d) {
		return this.actividades.stream()
						.filter(a -> a.estaEnPeriodo(d))
						.mapToDouble(a -> a.montoACobrar())
						.sum();
	}
	
	public double montoPenalizacion(DateLapse d) {
		/*Set<String> IPs = new HashSet<String>();
		List<Actividad> actividadesEnPeriodo = this.actividades.stream()
															.filter(a -> a.estaEnPeriodo(d))
															.toList();
		actividadesEnPeriodo.forEach(a -> IPs.add(a.getIP()));
		
		return plan.calcularPenalizacion(IPs.size(), this.calcularAntiguedad());*/
		int cantIps = this.actividades.stream()
						.filter(a -> a.estaEnPeriodo(d))
						.map(a -> a.getIP())
						.collect(Collectors.toSet()).size();
		return this.plan.calcularPenalizacion(cantIps, this.calcularAntiguedad());
	}
	
	public double montoTotal(DateLapse d) {
		double total = this.montoBase();
		
		total += this.montoPenalizacion(d);
		
		total += this.montoTotal(d);
		return total;
	}
}
