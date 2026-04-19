package videoStore;

public abstract class Statement {

    public String print(Customer customer) {
        StringBuilder result = new StringBuilder();
        result.append(header(customer));

        for (Rental rental : customer.getRentals()) {
            result.append(rentalLine(rental));
        }

        result.append(footer(customer));
        return result.toString();
    }

    protected abstract String header(Customer customer);
    protected abstract String footer(Customer customer);
    protected abstract String rentalLine(Rental rental);
}
