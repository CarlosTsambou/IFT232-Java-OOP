package videoStore.tests;
import java.time.LocalDate;
import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import videoStore.*;

public class RentalTest {
    private Movie childMovie, newMovie, regularMovie, unpopularMovie;

    @Before
    public void setup() {
        childMovie = new Movie("Child", Movie.CHILDRENS);
        newMovie = new Movie("New", Movie.NEW_RELEASE);
        regularMovie = new Movie("Regular", Movie.REGULAR);
        unpopularMovie = new Movie("Unpopular", Movie.UNPOPULAR);
    }

    @Test
    public void testUnpopularPrice() {
        Rental rental = new Rental(unpopularMovie, 5);
        assertEquals(2.0, rental.amount(), 0.01); // Montant fixe
        assertEquals(3, rental.points()); // Points fixes
    }

    @Test
   public void testDynamicPricing() {
       Movie movie = new Movie("Dynamic", Movie.REGULAR);
       movie.setPriceCode(Movie.NEW_RELEASE, LocalDate.of(2023, 1, 1));
       
      // Prix avant 2023 (REGULAR)
       Rental oldRental = new Rental(movie, LocalDate.of(2022, 12, 31), 2);
       assertEquals(2.0, oldRental.amount(), 0.01); // 2 jours en REGULAR = 2 + 0 = 2$       
       // Prix après 2023 (NEW_RELEASE)
       Rental newRental = new Rental(movie, LocalDate.of(2023, 1, 2), 2);
       assertEquals(6.0, newRental.amount(), 0.01); // 2 jours en NEW_RELEASE = 2 * 3 = 6$
//        
       Rental exactDateRental = new Rental(movie, LocalDate.of(2023, 1, 1), 2);
       assertEquals(6.0, exactDateRental.amount(), 0.01); // Doit utiliser NEW_RELEASE
       }
    public void testPriceBeforeFirstChange() {
        Movie movie = new Movie("Test", Movie.REGULAR);
        movie.setPriceCode(Movie.NEW_RELEASE, LocalDate.of(2023, 1, 1));
        
        Rental rental = new Rental(movie, LocalDate.of(1990, 1, 1), 2);
        assertEquals(2.0, rental.amount(), 0.01); // Doit utiliser REGULAR
    }
}