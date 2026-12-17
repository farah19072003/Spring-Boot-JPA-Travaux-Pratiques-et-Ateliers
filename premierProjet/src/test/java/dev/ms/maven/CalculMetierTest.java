package dev.ms.maven;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class CalculMetierTest {
	private static CalculMetier metier;
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		metier = new CalculMetier();
	}
	@Test 
	public void testSomme() {
		assertTrue(metier.somme(5, 2) == 7); 
	}
	@Test 
	public void testProduit() {
		assertTrue(metier.produit(5, 2) == 10); 
	}
	@Test
	public void testDivision() {
		assertTrue(metier.division(6, 2) == 3);
	}
	

}
