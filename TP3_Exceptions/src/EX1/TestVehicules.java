package EX1;
import java.util.ArrayList;
public class TestVehicules {

	public static void main(String[] args) {
		 ArrayList<Vehicule> liste = new ArrayList<>();
	        liste.add(new Voiture());
	        liste.add(new Moto());
	        liste.add(null); // élément null pour tester l'exception

	        for (Vehicule v : liste) {
	            try {
	                if (v == null) {
	                    throw new NullPointerException("Le véhicule est null.");
	                }

	                v.seDeplacer();
	                if (v instanceof VehiculeTerrestre) {
	                    ((VehiculeTerrestre) v).afficherRoues();
	                }

	            } catch (NullPointerException e) {
	                System.out.println("Erreur : " + e.getMessage());
	            } catch (Exception e) {
	                System.out.println("Erreur inattendue : " + e.getMessage());
	            } finally {
	                System.out.println("Fin du traitement pour cet élément.\n");
	            }
	        }

	        System.out.println("Fin du programme.");
	    }

}
