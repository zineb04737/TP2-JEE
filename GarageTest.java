package com.garage;

public class GarageTest {

	public static void main(String[] args) {
		        System.out.println("Système de Gestion de Garage ");
		        System.out.println("detail de Voiture:");
		        Voiture v = new Voiture("Peugeot", "308", 2022, 4);
		        v.afficherDetails();
		        System.out.println("detail de Moto:");
		        Moto m = new Moto("kawazaki", "MT-07", 2023,11);
		        m.afficherDetails();
		   
		    
	}

}
