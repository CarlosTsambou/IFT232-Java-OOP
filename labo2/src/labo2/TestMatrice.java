package labo2;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class TestMatrice {

    double[][] data = {{3, 5, -3, 15}, {7, 10, 1, 2}, {-3, 2, -5, 6}};
    Matrice matrice = new Matrice(data);

    @Before
    public void setup() {

        matrice = new Matrice(data);

    }

    @Test
    public void testToString() {

        String resAttendu = "[3.0 5.0 -3.0 15.0]\n[7.0 10.0 1.0 2.0]\n[-3.0 2.0 -5.0 6.0]\n";
        // System.out.println(resAttendu);
        assertTrue(matrice.toString().equals(resAttendu));
    }

    @Test
    public void testEquals() {
        double[][] data2 = {{3, 5, -3, 15}, {7, 10, 1, 2}, {-3, 2, -5, 6}};
        Matrice matrice2 = new Matrice(data2);
        assertEquals(matrice2, matrice);
        assertTrue(matrice2.equals(matrice));
    }

    // Test pour vérifier des matrices de tailles différentes
    @Test
    public void testNotEqualsDifferentLength() {
        double[][] data3 = {{3, 5, -3, 15}, {7, 10, 1, 2}}; // Matrice de taille différente
        Matrice matrice3 = new Matrice(data3);
        assertFalse(matrice.equals(matrice3));
    }

    // Test pour vérifier des matrices avec des valeurs différentes
    @Test
    public void testNotEqualsDifferentValues() {
        double[][] data4 = {{3, 5, -3, 15}, {7, 10, 1, 2}, {-3, 2, -5, 7}}; // Dernière valeur différente
        Matrice matrice4 = new Matrice(data4);
        assertFalse(matrice.equals(matrice4));

    }

    @Test
    public void testMatriceNulle() {
        Matrice matriceNulle = Matrice.creerMatriceNulle(3, 4);
        double[][] expectedData = { { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 } };
        Matrice expectedMatrice = new Matrice(expectedData);
        assertEquals(expectedMatrice, matriceNulle);
        assertTrue(matriceNulle.equals(expectedMatrice));
    }

    @Test
    public void testMatriceIdentite() {
        Matrice matriceIdentite = Matrice.creerMatriceIdentite(3);
        double[][] expectedData = { { 1, 0, 0 }, { 0, 1, 0 }, { 0, 0, 1 } };
        Matrice expectedMatrice = new Matrice(expectedData);
        assertEquals(expectedMatrice, matriceIdentite);
        assertTrue(matriceIdentite.equals(expectedMatrice));
    }


    @Test
    public void testSousMatrice() {
        Matrice sousMatrice = matrice.sousMatrice(2, 3);
        double[][] expectedData = { { 2, 1, -1 }, { -3, -1, 2 } };
        Matrice expectedMatrice = new Matrice(expectedData);
        assertEquals(expectedMatrice, sousMatrice);
        assertTrue(sousMatrice.equals(expectedMatrice));
    }

    @Test
    public void testSousMatriceDimensionsInadmissibles() {
        assertThrows(IllegalArgumentException.class, () -> {
            matrice.sousMatrice(4, 3);
        });
    }
    @Test
    public void testGauss() {
        double[][] data5 = {{3, 5, -3, 15}, {7, 10, 1, 2}, {-3, 2, -5, 7}}; // Dernière valeur différente
        Matrice matrice5 = new Matrice(data5);
        //System.out.println(matrice5);
        matrice5.Gauss();
        System.out.println(matrice5);
        String resAttendu1 = "[1.0 0.0 0.0 4.15625]\n[0.0 1.0 0.0 -2.25]\n[0.0 0.0 1.0 -4.59375]\n";

        assertFalse(matrice5.toString().equals(resAttendu1));
    }
    @Test
    public void testGaussIdentite() {
        double[][] data5 = {{3, 5, -3, 15}, {7, 10, 1, 2}, {-3, 2, -5, 7}}; // Dernière valeur différente
        Matrice matrice5 = new Matrice(data5);
        matrice5.Gauss();
        Matrice matriceIdentite = Matrice.creerMatriceIdentite(3);

        System.out.println(matrice5.sousMatrice(3, 3));
        //System.out.println(resAttendu1);
        assertEquals(matrice5.sousMatrice(3, 3), matriceIdentite);
    }
}
