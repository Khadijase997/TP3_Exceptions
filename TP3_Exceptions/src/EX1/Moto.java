package EX1;

public class Moto extends VehiculeTerrestre {
	 public Moto() {
	        super(2);
	    }

	    @Override
	    public void seDeplacer() {
	        System.out.println("Je roule sur deux roues.");
	    }

}
