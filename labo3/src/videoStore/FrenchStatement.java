package videoStore;

public class FrenchStatement extends Statement {

    @Override
    protected String header(Customer customer) {
        return "Historique de location pour " + customer.getName() + "\n";
    }

    @Override
    protected String footer(Customer customer) {
        return "Montant du : " + customer.calculateTotalAmount() + "\n" +
                "Vous avez gagne " + customer.calculateTotalPoints() + " points de fidelite\n";
    }

    @Override
    protected String rentalLine(Rental rental) {
        return "\t" + rental.getMovie().getTitle() + "\t" + rental.calculateRentalAmount() + "\n";
    }
}
