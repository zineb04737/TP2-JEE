package EX3;

public class main {

	public static void main(String[] args) {
		 System.out.println(" Tableau Polymorphique");
	        
	       
	        Forme[] formes = new Forme[2];
	        formes[0] = new Cercle(5.0);
	        formes[1] = new Rectangle(4.0, 6.0);
	        for (int i = 0; i < formes.length; i++) {
	            System.out.println("Forme " + (i + 1) + ":");
	            formes[i].afficherType();
	            System.out.printf("Aire: %.2f\n\n", formes[i].calculerAire());
	        }

}
}
