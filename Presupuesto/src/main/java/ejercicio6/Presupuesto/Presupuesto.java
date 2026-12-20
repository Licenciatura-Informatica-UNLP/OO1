package ejercicio6.Presupuesto;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Presupuesto {
	private LocalDate fecha;
	private String cliente;
	private List<Item> Items;
	public Presupuesto(LocalDate fecha, String cliente) {
		this.fecha = fecha;
		this.cliente = cliente;
		Items = new ArrayList<Item>();
	}
	public Presupuesto(String cliente) {
		this.cliente = cliente;
		fecha = LocalDate.now();
		Items = new ArrayList<Item>();
	}
	public void agregarItem(Item item) {
		Items.add(item);
	}
	public double calcularTotal() {
		double total = 0;
		for(Item i : Items) {
			total += i.costo();
		}
		return total;
	}
	public LocalDate getFecha() {
		return fecha;
	}
	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}
	public String getCliente() {
		return cliente;
	}
	public void setCliente(String cliente) {
		this.cliente = cliente;
	}
	public List<Item> getItems() {
		return Items;
	}
	public void setItems(List<Item> items) {
		Items = items;
	}
	
}
