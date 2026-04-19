package videoStore;

public abstract class Price {
    public abstract double amount(int daysRented);
    public int points() { return 1; } // Par défaut
}

// Sous-classes de Price
class RegularPrice extends Price {
    @Override
    public double amount(int daysRented) {
        return 2 + (daysRented > 2 ? (daysRented - 2) * 1.5 : 0);
    }
}

class ChildrensPrice extends Price {
    @Override
    public double amount(int daysRented) {
        return 1.5 + (daysRented > 3 ? (daysRented - 3) * 1.5 : 0);
    }
}

class NewReleasePrice extends Price {
    @Override
    public double amount(int daysRented) {
        return daysRented * 3;
    }
    @Override
    public int points() { return 2; } // Bonus pour les nouvelles sorties
}

class UnpopularPrice extends Price {
    @Override
    public double amount(int daysRented) {
        return 2; // Montant fixe
    }
    @Override
    public int points() { return 3; } // Points fixes
}