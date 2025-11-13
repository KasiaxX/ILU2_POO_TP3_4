package scenario;

import personnages.*;
import produit.*;
import villageGaulois.Etal;

public class ScenarioTest {
	
	public static void main(String[] args) {
		Gaulois obelix = new Gaulois("Obelix", 5);
		Produit sanglier = new Sanglier(14, obelix);
		
		Produit poisson = new Poisson("mardi");
		System.out.println(poisson.decrireProduit());
        System.out.println(sanglier.decrireProduit());
		
		Etal<Sanglier> etal = new Etal<Sanglier>();
		
	}

}
