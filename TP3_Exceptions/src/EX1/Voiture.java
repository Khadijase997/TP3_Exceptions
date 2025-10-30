package EX1;

public class Voiture extends VehiculeTerrestre {
	 public Voiture() {
	        super(4);
	    }

	    @Override
	    public void seDeplacer() {
	        System.out.println("Je roule sur quatre roues.");
	    }

}
