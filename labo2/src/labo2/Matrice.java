package labo2;

import java.util.Arrays;

/*
 * Classe représentant une matrice. Composée d'une liste
 * de vecteurs. Chaque rangée de la matrice est un vecteur.
 */
public class Matrice {

	//private Vecteur[] lignes;
	public Vecteur[] lignes;

	public Matrice(double[][] dat) {

		lignes = new Vecteur[dat.length];

		for (int i = 0; i < dat.length; i++) {

			lignes[i] = new Vecteur(dat[i]);

		}
	}
	public static Matrice creerMatriceNulle(int lignes, int colonnes) {
		double[][] data = new double[lignes][colonnes];
		return new Matrice(data);
	}
	public static Matrice creerMatriceIdentite(int taille) {
		double[][] data = new double[taille][taille];
		for (int i = 0; i < taille; i++) {
			data[i][i] = 1.0;
		}
		return new Matrice(data);
	}

	/*
	 * Élimination Gaussienne. Let me google that for you... Implémentation
	 * suivant le pseudo-code classique.
	 */
	public void Gauss() {

		int noLigne = 0;
		for (Vecteur ligne : lignes) {
			double pivot = ligne.getValeur(noLigne);
			if (pivot != 0) {
				double pivotInverse = 1.0 / pivot;
				for (int i = 0; i < ligne.taille(); i++) {
					ligne.setValeur(i, ligne.getValeur(i) * pivotInverse);
				}
			}

			for (Vecteur ligneElim : lignes) {
				if (ligneElim != ligne) {
					double f = ligneElim.getValeur(noLigne);
					for (int i = 0; i < ligneElim.taille(); ++i) {
						ligneElim.setValeur(i, ligneElim.getValeur(i) - f * ligne.getValeur(i));
					}
				}
			}
			noLigne++;
		}
	}

	public Matrice sousMatrice(int lignes, int colonnes) {
		if (lignes < 0 || lignes > this.lignes.length || colonnes < 0 || colonnes > this.lignes[0].taille()) {
			throw new IllegalArgumentException("Dimensions inadmissibles !");
		}
		double[][] sousMatriceData = new double[lignes][colonnes];
		for (int i = 0; i < lignes; i++) {
			for (int j = 0; j < colonnes; j++) {
				sousMatriceData[i][j] = this.lignes[i].getValeur(j);
			}
		}
		return new Matrice(sousMatriceData);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		Matrice matrice = (Matrice) obj;
		if (this.lignes.length != matrice.lignes.length) {
			return false;
		}
		for (int i = 0; i < this.lignes.length; i++) {
			if (!egaliteDoublePrecision(this.lignes[i].taille(), matrice.lignes[i].taille(), 0.0001)){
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
		return Arrays.hashCode(lignes);
	}
		public String toString() {

		String res = "";

		for (Vecteur v : lignes) {
			res += v + "\n";
		}

		return res;
	}

	

}
