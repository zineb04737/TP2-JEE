package com.company;

public class Project {
	
	private String nomProjet;
	private Developer[] equipe;
    private int nombreDeveloppeurs;
    
    public Project(String nomProjet) {
        this.nomProjet = nomProjet;
        this.equipe = new Developer[5];
        this.nombreDeveloppeurs = 0;
    }
    
   
    public void ajouterDeveloppeur(Developer dev) {
        if (nombreDeveloppeurs < equipe.length) {
            equipe[nombreDeveloppeurs] = dev;
            nombreDeveloppeurs++;
       
        } else {
            System.out.println("L'équipe est complete impossible d'ajouter !");
        }
    }
    
    public void afficherEquipe() {
    	        System.out.println("Projet: " + nomProjet );
    	        
    	        if (nombreDeveloppeurs == 0) {
    	            System.out.println("Aucun développeur dans l'équipe.");
    	        } else {
    	            for (int i = 0; i < nombreDeveloppeurs; i++) {
    	                System.out.println( equipe[i].getNom());
    	            }
    	        }
    	        System.out.println("Nombre total de développeurs: " + nombreDeveloppeurs);
    	       
    	    }
}
   


