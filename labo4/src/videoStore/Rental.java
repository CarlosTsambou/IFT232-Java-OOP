package videoStore;

import java.time.LocalDate;

public class Rental {
    private int daysRented;
    private Movie movie;
    private LocalDate date;

    public Rental(Movie movie, LocalDate date, int daysRented) {
        this.movie = movie;
        this.date = date;
        this.daysRented = daysRented;
    }

    public Rental(Movie movie, int daysRented) {
        this(movie, LocalDate.now(), daysRented);
    }

    public double amount() {
        return movie.amount(daysRented, date);
    }

    public int points() {
        return movie.points(date);
    }

    // Getters...
    public Movie getMovie() { return movie; }
    public LocalDate getDate() { return date; }
    public int getDaysRented() { return daysRented; }
}