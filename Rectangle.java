package EX3;

public class Rectangle extends Forme {

	private double longueur;
	private double largeur;

	public Rectangle(double lo, double la) {
	        this.longueur=lo;
	        this.largeur=la;
	    }
	 
	@Override
	public double calculerAire() {
		return longueur*largeur;
	}
	 @Override
	    public void afficherType() {
		 System.out.println("Type:Rectangle");
	 }

}
