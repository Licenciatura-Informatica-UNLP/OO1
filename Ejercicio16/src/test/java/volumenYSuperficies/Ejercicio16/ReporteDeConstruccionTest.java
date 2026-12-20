package volumenYSuperficies.Ejercicio16;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ReporteDeConstruccionTest {

    private ReporteDeConstruccion reporte;
    private Cilindro cilindroHierroRojo;
    private Esfera esferaHierroAzul;
    private PrismaRectangular prismaAceroRojo;

    @BeforeEach
    public void setUp() {
        reporte = new ReporteDeConstruccion();

        // Cilindro: radio = 2.0, h = 5.0, material = "Hierro", color = "Rojo"
        // Volumen: PI * 2^2 * 5 = 20 * PI (~62.831853)
        // Superficie: 2 * PI * 2 * 5 + 2 * PI * 2^2 = 20*PI + 8*PI = 28 * PI (~87.964594)
        cilindroHierroRojo = new Cilindro(2.0, 5.0, "Rojo", "Hierro");

        // Esfera: radio = 3.0, material = "Hierro", color = "Azul"
        // Volumen: (4/3) * PI * 3^3 = 36 * PI (~113.097335)
        // Superficie: 4 * PI * 3^2 = 36 * PI (~113.097335)
        esferaHierroAzul = new Esfera(3.0, "Hierro", "Azul");

        // Prisma Rectangular: ladoMayor = 4.0, ladoMenor = 2.0, altura = 3.0, color = "Rojo", material = "Acero"
        // Volumen: 4 * 2 * 3 = 24.0
        // Superficie: 2 * (4*2 + 4*3 + 2*3) = 2 * (8 + 12 + 6) = 52.0
        prismaAceroRojo = new PrismaRectangular(4.0, 2.0, 3.0, "Rojo", "Acero");
    }

    @Test
    public void testCalcularVolumenCilindro() {
        double esperado = Math.PI * Math.pow(2.0, 2) * 5.0;
        assertEquals(esperado, cilindroHierroRojo.calcularVolumen(), 0.0001);
    }

    @Test
    public void testCalcularSuperficieCilindro() {
        double esperado = 2 * Math.PI * 2.0 * 5.0 + 2 * Math.PI * Math.pow(2.0, 2);
        assertEquals(esperado, cilindroHierroRojo.calcularSuperficie(), 0.0001);
    }

    @Test
    public void testCalcularVolumenEsfera() {
        double esperado = (4.0 / 3.0) * Math.PI * Math.pow(3.0, 3);
        assertEquals(esperado, esferaHierroAzul.calcularVolumen(), 0.0001);
    }

    @Test
    public void testCalcularSuperficieEsfera() {
        double esperado = 4 * Math.PI * Math.pow(3.0, 2);
        assertEquals(esperado, esferaHierroAzul.calcularSuperficie(), 0.0001);
    }

    @Test
    public void testCalcularVolumenPrisma() {
        assertEquals(24.0, prismaAceroRojo.calcularVolumen(), 0.0001);
    }

    @Test
    public void testCalcularSuperficiePrisma() {
        assertEquals(52.0, prismaAceroRojo.calcularSuperficie(), 0.0001);
    }

    @Test
    public void testVolumenDeMaterial() {
        reporte.agregarPieza(cilindroHierroRojo);
        reporte.agregarPieza(esferaHierroAzul);
        reporte.agregarPieza(prismaAceroRojo);

        // Suma de piezas de "Hierro": cilindro + esfera
        double volumenHierroEsperado = cilindroHierroRojo.calcularVolumen() + esferaHierroAzul.calcularVolumen();
        assertEquals(volumenHierroEsperado, reporte.volumenDeMaterial("Hierro"), 0.0001);

        // Suma de piezas de "Acero": solo el prisma
        assertEquals(24.0, reporte.volumenDeMaterial("Acero"), 0.0001);

        // Material inexistente
        assertEquals(0.0, reporte.volumenDeMaterial("Madera"), 0.0001);
    }

    @Test
    public void testSuperficieDeColor() {
        reporte.agregarPieza(cilindroHierroRojo);
        reporte.agregarPieza(esferaHierroAzul);
        reporte.agregarPieza(prismaAceroRojo);

        // Suma de piezas de color "Rojo": cilindro + prisma
        double superficieRojaEsperada = cilindroHierroRojo.calcularSuperficie() + prismaAceroRojo.calcularSuperficie();
        assertEquals(superficieRojaEsperada, reporte.superficieDeColor("Rojo"), 0.0001);

        // Color sin piezas
        assertEquals(0.0, reporte.superficieDeColor("Verde"), 0.0001);
    }
}