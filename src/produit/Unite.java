package produit;

public enum Unite {
	
	KILOGRAMME("kg"),
	GRAMME("g"),
	LITRE("l"),
	CENTILITRE("cl"),
	MILILITRE("ml"),
	PIECE("pieces");
	
	private String valeur;
	
	Unite(String valeur){
		this.valeur = valeur;
	}
	
	public String getValeur() {
		return valeur;
	}
	
	

}
