package ar.edu.unlp.info.oo1;

public class BalanzaElectronica 
{
    public static void main( String[] args ) {
        Producto p1 = new Producto("Queso crema", 100, 140);
        Producto p2 = new Producto("Caca", 3, 100);
        Producto p3 = new Producto("Basura", 2.54, 52);
        Producto p4 = new Producto("El Pepe", 70, 1000);
        Balanza balanza = new Balanza();
        balanza.agregarProducto(p1);
        balanza.agregarProducto(p2);
        balanza.agregarProducto(p3);
        System.out.println(balanza.emitirTicket().toString());
        balanza.ponerEnCero();
        balanza.agregarProducto(p4);
        System.out.println(balanza.emitirTicket().toString());
    }
}
