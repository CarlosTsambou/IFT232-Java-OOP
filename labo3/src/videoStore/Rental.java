package videoStore;

/**
 * M. Fowler, et al., Refactoring, Improving the design of existing code,
 * Addison-Wiley, 2000. Exemple Chapitre 1
 * 
 * The class Rental is just a simple data class
 */

public class Rental {
	private int daysRented;
	private Movie movie;

	public Rental(Movie m, int d) {
		if (m == null) {
			throw new IllegalArgumentException("Le film ne peut pas être null");
		}
		movie = m;
		daysRented = d;
	}

	public int getDaysRented() {
		return daysRented;
	}

	public Movie getMovie() {
		return movie;
	}


	public int calculateFrequentRenterPoints() {
		int points = 1;
		if (getMovie().getPriceCode() == Movie.NEW_RELEASE) {
			points++;
		}
		return points;
	}

	public double calculateRentalAmount() {
		double amount = 0;
		switch (getMovie().getPriceCode()) {
			case Movie.REGULAR:
				amount = 2;
				if (getDaysRented() > 2)
					amount += (getDaysRented() - 2) * 1.5;
				break;
			case Movie.NEW_RELEASE:
				amount = getDaysRented() * 3;
				break;
			case Movie.CHILDRENS:
				amount = 1.5;
				if (getDaysRented() > 3)
					amount += (getDaysRented() - 3) * 1.5;
				break;
		}
		return amount;
	}
}
