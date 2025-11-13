package produit;

import personnages.Gaulois;

public class Sanglier extends Produit{
	double poids;
	Gaulois chasseur;
	
	public Sanglier(double poids, Gaulois chasseur) {
		super("senglier", Unite.KILOGRAMME);
		this.poids = poids;
		this.chasseur = chasseur;
		
	}

	@Override
	public String decrireProduit() {
		return "Sanglier de " + poids + " " + getUnite().getValeur() + " chassé par " + chasseur.getNom();
	}

}
