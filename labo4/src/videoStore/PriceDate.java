package videoStore;

import java.time.LocalDate;

public class PriceDate implements Comparable<PriceDate> {
    private Price price;
    private LocalDate date;

    public PriceDate(Price price, LocalDate date) {
        this.price = price;
        this.date = date;
    }

    public Price getPrice() { return price; }
    public LocalDate getDate() { return date; }

    @Override
    public int compareTo(PriceDate other) {
        return this.date.compareTo(other.date);
    }
}