package videoStore.tests;

import org.junit.Before;
import org.junit.Test;
import videoStore.Movie;
import videoStore.Rental;

import static org.junit.Assert.assertEquals;

public class RentalTest {
    private Movie regularMovie;
    private Movie newReleaseMovie;
    private Movie childrenMovie;
    private static final double DELTA = 0.01;

    @Before
    public void setUp() {
        regularMovie = new Movie("Regular Movie", Movie.REGULAR);
        newReleaseMovie = new Movie("New Release Movie", Movie.NEW_RELEASE);
        childrenMovie = new Movie("Children's Movie", Movie.CHILDRENS);
    }

    @Test
    public void testCalculateRentalAmount_RegularMovie() {
        Rental rental1 = new Rental(regularMovie, 1); // Moins de 2 jours
        Rental rental2 = new Rental(regularMovie, 3); // Plus de 2 jours

        assertEquals(2.0, rental1.calculateRentalAmount(), DELTA);
        assertEquals(3.5, rental2.calculateRentalAmount(), DELTA);
    }

    @Test
    public void testCalculateRentalAmount_NewReleaseMovie() {
        Rental rental = new Rental(newReleaseMovie, 4);

        assertEquals(12.0, rental.calculateRentalAmount(), DELTA);
    }

    @Test
    public void testCalculateRentalAmount_ChildrenMovie() {
        Rental rental1 = new Rental(childrenMovie, 2);
        Rental rental2 = new Rental(childrenMovie, 4);

        assertEquals(1.5, rental1.calculateRentalAmount(), DELTA);
        assertEquals(3.0, rental2.calculateRentalAmount(), DELTA);
    }

    @Test
    public void testCalculateFrequentRenterPoints() {
        Rental regularRental = new Rental(regularMovie, 5);
        Rental newReleaseRental1 = new Rental(newReleaseMovie, 1);
        Rental newReleaseRental2 = new Rental(newReleaseMovie, 3);

        assertEquals(1, regularRental.calculateFrequentRenterPoints());
        assertEquals(2, newReleaseRental1.calculateFrequentRenterPoints());
        assertEquals(2, newReleaseRental2.calculateFrequentRenterPoints());
    }
}
