package videoStore;

import java.util.Vector;

public class Customer {
	private String name;
	private Vector<Rental> rentals = new Vector<>();

	public Customer(String name) {
		this.name = name;
	}

	public void addRentals(Rental rental) {
		rentals.add(rental);
	}

	public String getName() {
		return name;
	}

	public Vector<Rental> getRentals() {
		return rentals;
	}

	public double calculateTotalAmount() {
		double totalAmount = 0;
		for (Rental rental : rentals) {
			totalAmount += rental.calculateRentalAmount();
		}
		return totalAmount;
	}

	public int calculateTotalPoints() {
		int points = 0;
		for (Rental rental : rentals) {
			points += rental.calculateFrequentRenterPoints();
		}
		return points;
	}

	public String englishStatement() {
		return new EnglishStatement().print(this);
	}

	public String frenchStatement() {
		return new FrenchStatement().print(this);
	}
}
