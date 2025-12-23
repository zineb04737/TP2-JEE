package com.garage;

public class Voiture extends Vehicule {

	private int nombreDePortes;
	
	public Voiture(String marque, String modele, int annee, int n) {
		super(marque,modele,annee);
		this.nombreDePortes=n;
		}
	
	 @Override
	public void afficherDetails() {
	        super.afficherDetails();
	        System.out.println("Nombre de portes : " + nombreDePortes);
	    }

}

   


