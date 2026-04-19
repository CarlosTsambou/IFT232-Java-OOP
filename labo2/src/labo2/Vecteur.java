package labo2;


/*
 * Classe représentant un vecteur. 
 */

import java.util.Arrays;

public class Vecteur {
	
	public double valeurs[];
	
	
	public Vecteur(double [] valeurs){
		
		this.valeurs = new double[valeurs.length];
		for(int i=0;i<valeurs.length;i++){
			
			this.valeurs[i]=valeurs[i];			
		}		
	}
	public static Vecteur creerVecteurNul(int taille) {
		double[] valeurs = new double[taille];
		return new Vecteur(valeurs);
	}
	
	public String toString(){
		
		String res="[";
		for (double v:valeurs){
			res+=v+" ";
		}
		return  res.substring(0, res.length()-1)+"]";
	}
	
	public int taille(){
		return valeurs.length;
	}
	
	public double getValeur(int pos){
		return valeurs[pos];
	}
	
	public void setValeur(int pos,double val){
		valeurs[pos]=val;
	}

	public Vecteur sousVecteur(int taille) {
		if (taille < 0 || taille > this.taille()) {
			throw new IllegalArgumentException("dimension inadmissible !");
		}
		return new Vecteur(Arrays.copyOfRange(valeurs, 0, taille));
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		Vecteur vecteur = (Vecteur) obj;
		if (this.taille() != vecteur.taille()) {
			return false;
		}
		for (int i = 0; i < this.taille(); i++) {
			if (!egaliteDoublePrecision(this.getValeur(i), vecteur.getValeur(i), 0.0001)) {
				return false;
			}
		}
		return true;
	}

	private boolean egaliteDoublePrecision(double a, double b, double precision) {
		return Math.abs(a - b) < precision;
	}

	@Override
	public int hashCode() {
		return Arrays.hashCode(valeurs);
	}
}
