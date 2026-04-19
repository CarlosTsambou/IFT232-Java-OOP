package videoStore.tests;

import static org.junit.Assert.assertEquals;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import videoStore.Customer;
import videoStore.Movie;
import videoStore.Rental;

public class CustomerTest {

	private Customer grandmaman;
	private Movie[] movies;
	private Rental[] rentals;

	@Before
	public void setup() {
		// Initialisation des films
		movies = new Movie[5];
		movies[0] = new Movie("Caillou a le cancer", Movie.CHILDRENS);
		movies[1] = new Movie("Fast and furious 38: Diesel Cars vs Google Cars", Movie.NEW_RELEASE);
		movies[2] = new Movie("31 Jump Street: Ninja Academy", Movie.NEW_RELEASE);
		movies[3] = new Movie("Les oiseaux se cachent pour mourir", Movie.REGULAR);
		movies[4] = new Movie("Les gars chauds se cachent pour vomir", Movie.REGULAR);

		// Initialisation du client
		grandmaman = new Customer("Grand-môman");

		// Création des locations et ajout au client
		rentals = new Rental[5];
		rentals[0] = new Rental(movies[0], 4);
		rentals[1] = new Rental(movies[1], 1);
		rentals[2] = new Rental(movies[2], 2);
		rentals[3] = new Rental(movies[3], 7);
		rentals[4] = new Rental(movies[4], 1);

		for (Rental rental : rentals) {
			grandmaman.addRentals(rental);
		}
	}

	@Test
	public void testWholeTextStatement() {
		// Test pour l'anglais
		String expectedEnglish = "Rental Record for Grand-môman\n";
		expectedEnglish += "\tCaillou a le cancer\t3.0\n";
		expectedEnglish += "\tFast and furious 38: Diesel Cars vs Google Cars\t3.0\n";
		expectedEnglish += "\t31 Jump Street: Ninja Academy\t6.0\n";
		expectedEnglish += "\tLes oiseaux se cachent pour mourir\t9.5\n";
		expectedEnglish += "\tLes gars chauds se cachent pour vomir\t2.0\n";
		expectedEnglish += "Amount owed is 23.5\n";
		expectedEnglish += "You earned 7 frequent renter points\n";

		assertEquals(expectedEnglish, grandmaman.englishStatement());

		// Test pour le français
		String expectedFrench = "Historique de location pour Grand-môman\n";
		expectedFrench += "\tCaillou a le cancer\t3.0\n";
		expectedFrench += "\tFast and furious 38: Diesel Cars vs Google Cars\t3.0\n";
		expectedFrench += "\t31 Jump Street: Ninja Academy\t6.0\n";
		expectedFrench += "\tLes oiseaux se cachent pour mourir\t9.5\n";
		expectedFrench += "\tLes gars chauds se cachent pour vomir\t2.0\n";
		expectedFrench += "Montant du : 23.5\n";
		expectedFrench += "Vous avez gagne 7 points de fidelite\n";

		assertEquals(expectedFrench, grandmaman.frenchStatement());
	}


	@Test
	public void testCalculateTotalAmount() {
		double expectedTotalAmount = 0;
		for (Rental rental : rentals) {
			expectedTotalAmount += rental.calculateRentalAmount();
		}
		assertEquals(expectedTotalAmount, grandmaman.calculateTotalAmount(), 0.01);
	}

	@Test
	public void testCalculateFrequentRenterPoints() {
		int expectedFrequentRenterPoints = 0;
		for (Rental rental : rentals) {
			expectedFrequentRenterPoints += rental.calculateFrequentRenterPoints();
		}

		assertEquals(expectedFrequentRenterPoints, grandmaman.calculateTotalPoints());
	}

	@Test
	public void testStatement() {
		String expectedStatement = "Rental Record for John Doe\n"
				+ "\tMovie 1\t6.5\n"
				+ "\tMovie 2\t9.0\n"
				+ "\tMovie 3\t1.5\n"
				+ "Amount owed is 17.0\n"
				+ "You earned 4 frequent renter points\n";

		Customer customer = new Customer("John Doe");
		customer.addRentals(new Rental(new Movie("Movie 1", Movie.REGULAR), 5));
		customer.addRentals(new Rental(new Movie("Movie 2", Movie.NEW_RELEASE), 3));
		customer.addRentals(new Rental(new Movie("Movie 3", Movie.CHILDRENS), 2));

		assertEquals(expectedStatement, customer.englishStatement());
	}

	@After
	public void teardown() {
		grandmaman = null;
		movies = null;
		rentals = null;
	}
}
