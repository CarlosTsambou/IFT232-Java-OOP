package labo2;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import java.util.Arrays;

public class TestEquation {
    private Equation eq1;
    private Equation eq2;

    @Before
    public void setUp() {
        eq1 = new Equation();
        eq2 = new Equation();
    }

    @Test
    public void testLire() {
        eq1.lire("3x + 5y -2z = 0");
        assertEquals(Arrays.asList('x', 'y', 'z'), eq1.getVariables());
        assertArrayEquals(new double[]{3, 5, -2}, eq1.valeurs, 0.0001);
        assertEquals(0, eq1.getTermeConstant(), 0.0001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testLireSansEgal() {
        eq2.lire("3x + 5y -2z");
    }

    @Test
    public void testToString() {
        eq1.lire("3x + 5y -2z = 0");
        assertEquals("3.0x + 5.0y -2.0z = 0.0", eq1.toString());
    }

    @Test
    public void testVerifierSolution() {
        eq1.lire("3x + 5y -2z = 0");

        double[] sol1 = {1, -1, 2};
        Vecteur solution1 = new Vecteur(sol1);
        assertFalse(eq1.verifierSolution(solution1));

        double[] sol2 = {0, 0, 0};
        Vecteur solution2 = new Vecteur(sol2);
        assertTrue(eq1.verifierSolution(solution2));
    }

    @Test
    public void testEquals() {
        eq1.lire("3x + 5y -2z = 0");
        eq2.lire("3x + 5y -2z = 0");
        assertEquals(eq1, eq2);
    }
}
