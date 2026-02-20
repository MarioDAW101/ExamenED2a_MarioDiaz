package examen;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class FechaTest {

	@Test
	void CP1() {
		boolean esperado = Fecha.validarFecha(0, 0, 0);
		boolean resultado = false;
		assertEquals(esperado,resultado);
	}
	
	@Test
	void CP2() {
		boolean esperado = Fecha.validarFecha(1, 0, 0);
		boolean resultado = false;
		assertEquals(esperado,resultado);
	}

	@Test
	void CP3() {
		boolean esperado = Fecha.validarFecha(1, 1, 0);
		boolean resultado = false;
		assertEquals(esperado,resultado);
	}
	
	@Test
	void CP4() {
		boolean esperado = Fecha.validarFecha(32, 1, 1);
		boolean resultado = false;
		assertEquals(esperado,resultado);
	}
	
	@Test
	void CP5() {
		boolean esperado = Fecha.validarFecha(1, 13, 1);
		boolean resultado = false;
		assertEquals(esperado,resultado);
	}
}
