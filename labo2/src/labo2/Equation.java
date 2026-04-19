package labo2;

import java.util.ArrayList;
//import java.util.Arrays;
import java.util.List;

public class Equation extends Vecteur {
    private List<Character> variables; // Variables (ex: x, y, z)
    private double termeConstant;      // Terme constant (b)

    // Constructeur par défaut
    public Equation() {
        super(new double[0]);
        this.variables = new ArrayList<>();
        this.termeConstant = 0;
    }

    // Getter et Setter pour le terme constant

    public void lire(String source) {
        if (!source.contains("=")) {
            throw new IllegalArgumentException("Format d'équation invalide : il manque '='.");
        }
        String[] parts = source.split("=");
        String coeffsPart = parts[0].trim();
        this.termeConstant = Double.parseDouble(parts[1].trim());

        String[] termes = coeffsPart.split(" ");
        List<Double> coefficients = new ArrayList<>();
        List<Character> vars = new ArrayList<>();
        double coefficient = 0;
        boolean negatif = false;

        for (String terme : termes) {
            terme = terme.trim();
            if (terme.isEmpty()) continue;

            if (terme.equals("+")) {
                negatif = false;
            } else if (terme.equals("-")) {
                negatif = true;
            } else {
                int i = 0;
                while (i < terme.length() && (Character.isDigit(terme.charAt(i)) || terme.charAt(i) == '.')) {
                    i++;
                }
                String coefStr = (i == 0) ? "1" : terme.substring(0, i);
                char variable = terme.charAt(i);

                coefficient = Double.parseDouble(coefStr);
                if (negatif) coefficient *= -1;

                coefficients.add(coefficient);
                vars.add(variable);

                negatif = false;
            }
        }

        // Mise à jour des attributs
        this.valeurs = new double[coefficients.size()];
        for (int i = 0; i < coefficients.size(); i++) {
            this.valeurs[i] = coefficients.get(i);
        }
        this.variables = vars;
    }

    @Override
    public String toString() {
        if (this.taille() == 0) return "0 = " + termeConstant;

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.taille(); i++) {
            if (i > 0 && this.getValeur(i) >= 0) {
                sb.append(" + ");
            }
            sb.append(this.getValeur(i)).append(this.variables.get(i));
        }
        sb.append(" = ").append(termeConstant);
        return sb.toString();
    }
    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        Equation equation = (Equation) obj;
        return this.variables.equals(equation.variables) &&
                Math.abs(this.termeConstant - equation.termeConstant) < 0.0001;
    }

    @Override
    public int hashCode() {
        return 31 * super.hashCode() + Double.hashCode(termeConstant) + variables.hashCode();
    }

    public double getTermeConstant() {
        return termeConstant;
    }

    public void setTermeConstant(double termeConstant) {
        this.termeConstant = termeConstant;
    }
    public List<Character> getVariables() {
        return variables;
    }
}
