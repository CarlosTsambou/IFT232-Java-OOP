package videoStore;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Movie {
    private String title;
    private List<PriceDate> priceHistory;

    public static final Price REGULAR = new RegularPrice();
    public static final Price NEW_RELEASE = new NewReleasePrice();
    public static final Price CHILDRENS = new ChildrensPrice();
    public static final Price UNPOPULAR = new UnpopularPrice();

    public Movie(String title, Price initialPrice) {
        this.title = title;
        this.priceHistory = new ArrayList<>();
        // Ajouter le prix initial avec une date très ancienne
        this.priceHistory.add(new PriceDate(initialPrice, LocalDate.MIN));
    }
    public String getTitle() {
        return title;
    }

    public Price getPriceCode(LocalDate date) {
        if (priceHistory.isEmpty()) {
            throw new IllegalStateException("No price history available");
        }
        
        // Trier par date croissante
        Collections.sort(priceHistory);
        
        Price applicablePrice = null;
        for (PriceDate pd : priceHistory) {
            if (pd.getDate().isAfter(date)) {
                break;
            }
            applicablePrice = pd.getPrice();
        }
        
        // Si aucun prix trouvé (toutes les dates sont futures), retourne le plus ancien
        return applicablePrice != null ? applicablePrice : priceHistory.get(0).getPrice();
    }
    public void setPriceCode(Price newPrice, LocalDate date) {
        // Vérifier que la date est valide
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null");
        }
        priceHistory.add(new PriceDate(newPrice, date));
    }
    public double amount(int daysRented, LocalDate date) {
        return getPriceCode(date).amount(daysRented);
    }

    public int points(LocalDate date) {
        return getPriceCode(date).points();
    }
}