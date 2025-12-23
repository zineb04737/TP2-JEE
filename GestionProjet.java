package com.company;

public class GestionProjet {

	public static void main(String[] args) {
		System.out.println("Gestion de Projet :");
		 Developer d1 = new Developer("Nabih zzzzz");
	     Developer d2 = new Developer("Benani aaaaa");
	     Developer d3 = new Developer("Abdou hhhhh");
	        
	        Project P = new Project("Application Mobile E-Commerce");
	        
	        System.out.println("Ajout des développeurs au projet:");
	        P.ajouterDeveloppeur(d1);
	        P.ajouterDeveloppeur(d2);
	        P.ajouterDeveloppeur(d3);
	    
	        P.afficherEquipe();
	}

}
