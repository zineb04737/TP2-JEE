package com.garage;

public class Moto extends Vehicule {

	private int cylindree;
	
	public Moto(String marque, String modele, int annee,int c) {
		super(marque, modele, annee);
		this.cylindree=c;
		
	}
	
	@Override
    public void afficherDetails() {
        super.afficherDetails();
        System.out.println("Cylindrée : " + cylindree );
    }

}

    
