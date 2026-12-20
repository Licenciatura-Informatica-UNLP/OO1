package parciales.parciales;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import caca.*;


public class ContratoDePlantaTest {
	Empleado e1;
	Empleado e2;
	Empleado e3;
	Empleado e4;
	ContratoDePlanta c1;
	ContratoDePlanta c2;
	ContratoDePlanta c3;
	ContratoDePlanta c4;
	@BeforeEach
	void setUp() {
		e1 = new Empleado("juan",LocalDate.now(),0,false);
		e2 = new Empleado("juan",LocalDate.now(),0,true);
		e3 = new Empleado("juan",LocalDate.now(),1,false);
		e4 = new Empleado("juan",LocalDate.now(),1,false);

		c1 = new ContratoDePlanta(LocalDate.of(2015, 1, 1), 100, 100, 100);
		c2 = new ContratoDePlanta(LocalDate.of(2016, 1, 1), 100, 100, 100);
		c3 = new ContratoDePlanta(LocalDate.of(2017, 1, 1), 100, 100, 100);
		c4 = new ContratoDePlanta(LocalDate.of(2020, 1, 1), 100, 100, 100);
		
		e1.agregarContrato(c1);
		e2.agregarContrato(c4);
		e3.agregarContrato(c4);
		e4.agregarContrato(c4);
	}
	
	@Test
	void sueldoMensualTestFechas() {
		assertEquals(125,c1.calcularSueldoBasico(e1));
		assertEquals(100,c2.calcularSueldoBasico(e1));
		assertEquals(100,c3.calcularSueldoBasico(e1));
	}
	
	@Test 
	void sueldoMensualTestEstadoCivil() {
		assertEquals(100,c4.calcularSueldoBasico(e1));
		assertEquals(105,c4.calcularSueldoBasico(e2));
	}
	
	@Test
	void sueldoMensualTestHijos() {
		assertEquals(100,c4.calcularSueldoBasico(e1));
		assertEquals(200,c4.calcularSueldoBasico(e3));
		assertEquals(300,c4.calcularSueldoBasico(e4));
	}
}
