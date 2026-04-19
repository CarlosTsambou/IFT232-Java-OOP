package labo2.tests;


import org.junit.Before;
import org.junit.Test;

import labo2.Vecteur;

import static org.junit.Assert.*;

public class TestVecteur {

	double[] s1 = { 1, 2, 3, 14 };			
	Vecteur l1 = new Vecteur(s1);	
	
	
	@Before
	public void setup(){		
				
		l1 = new Vecteur(s1);	
		
	}

	@Test
	public void testToString() {
		
		String resAttendu = "[1.0 2.0 3.0 14.0]";
		
		assertTrue(l1.toString().equals(resAttendu));
	}
	@Test
	public void testEquals() {

		double[] s2 = { 1, 2, 3, 14 };
		Vecteur resAttendu = new Vecteur(s2);	
		
		assertEquals(resAttendu,l1);
		assertTrue(l1.equals(resAttendu));
		
	}
	// Test pour vérifier des vecteurs de tailles différentes
	@Test
	public void testNotEqualsDifferentLength() {
		double[] s3 = { 1, 2, 3 };
		Vecteur l2 = new Vecteur(s3);
		assertFalse(l1.equals(l2));
	}

	// Test pour vérifier des vecteurs avec des valeurs différentes
	@Test
	public void testNotEqualsDifferentValues() {
		double[] s4 = { 1, 2, 3, 15 };
		Vecteur l3 = new Vecteur(s4);
		assertFalse(l1.equals(l3));
	}

	@Test
	public void testSousVecteur() {
		Vecteur sousVecteur = l1.sousVecteur(3);
		double[] expected = { 1, 2, 3 };
		assertEquals(new Vecteur(expected), sousVecteur);
		assertTrue(sousVecteur.equals(new Vecteur(expected)));
	}

	@Test
	public void testSousVecteurTailleInadmissible() {
		assertThrows(IllegalArgumentException.class, () -> {
			l1.sousVecteur(5);
		});
	}
	@Test
	public void testVecteurNul() {
		Vecteur vecteurNul = Vecteur.creerVecteurNul(4);
		double[] expected = { 0, 0, 0, 0 };
		assertEquals(new Vecteur(expected), vecteurNul);
		assertTrue(vecteurNul.equals(new Vecteur(expected)));
	}

}
