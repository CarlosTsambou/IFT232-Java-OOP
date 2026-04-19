package videoStore;

public class EnglishStatement extends Statement {

    @Override
    protected String header(Customer customer) {
        return "Rental Record for " + customer.getName() + "\n";
    }

    @Override
    protected String footer(Customer customer) {
        return "Amount owed is " + customer.calculateTotalAmount() + "\n" +
                "You earned " + customer.calculateTotalPoints() + " frequent renter points\n";
    }

    @Override
    protected String rentalLine(Rental rental) {
        return "\t" + rental.getMovie().getTitle() + "\t" + rental.calculateRentalAmount() + "\n";
    }
}
