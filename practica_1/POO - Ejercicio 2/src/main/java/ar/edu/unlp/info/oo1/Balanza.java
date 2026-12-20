package ar.edu.unlp.info.oo1;

import java.util.ArrayList;
import java.util.List;

public class Balanza {
    private int cantidadDeProductos = 0;
    private double precioTotal = 0;
    private double pesoTotal = 0;
    private List<Producto> productos = new ArrayList<Producto>();
    
    public List<Producto> getProductos(){
    	return productos;
    }
    
    public void ponerEnCero() {
        this.cantidadDeProductos = 0;
        this.precioTotal = 0;
        this.pesoTotal = 0;
        productos.clear();
    }

    public void agregarProducto(Producto prod) {
        this.cantidadDeProductos++;
        this.precioTotal+= prod.getPrecio();
        this.pesoTotal+= prod.getPeso();
        productos.add(prod);
    }

    public Ticket emitirTicket() {
        return new Ticket(productos, pesoTotal, precioTotal, cantidadDeProductos);
    }

        public int getCantidadDeProductos() {
        return this.cantidadDeProductos;
    }

    public double getPrecioTotal() {
        return this.precioTotal;
    }

    public double getPesoTotal() {
        return this.pesoTotal;
    }
}
