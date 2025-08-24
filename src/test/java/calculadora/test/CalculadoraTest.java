package calculadora.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import calculadora.modelo.Calculadora;

public class CalculadoraTest {
	private Calculadora calc;

	@BeforeEach
	void setUp() {
		calc = new Calculadora();
	}

	@Test
	void soma_deveSomarDoisInteiros() {
		assertEquals(7, calc.somar(3, 4));
		assertEquals(0, calc.somar(-2, 2));
		assertEquals(-5, calc.somar(-2, -3));
	}

	@Test
	void subtracao_deveSubtrairDoisInteiros() {
		assertEquals(1, calc.subtrair(5, 4));
		assertEquals(-1, calc.subtrair(2, 3));
		assertEquals(0, calc.subtrair(5, 5));
	}

	@Test
	void multiplicacao_deveMultiplicarDoisInteiros() {
		assertEquals(20, calc.multiplicar(5, 4));
		assertEquals(0, calc.multiplicar(0, 999));
		assertEquals(-10, calc.multiplicar(-2, 5));
		assertEquals(25, calc.multiplicar(-5, -5));
	}

	@Test
	void divisao_deveDividirDoisNumeros() {
		assertEquals(2.5, calc.dividir(5, 2), 0.0001);
		assertEquals(2.0, calc.dividir(10, 5), 0.0001);
		assertEquals(-2.5, calc.dividir(-5, 2), 0.0001);
	}

	@Test
	void divisao_deveLancarExcecaoQuandoDivisorZero() {
		assertThrows(IllegalArgumentException.class, () -> calc.dividir(10, 0));
		assertThrows(IllegalArgumentException.class, () -> calc.dividir(-5, 0));
	}
}
