package tp7_exeption.conversion;

public class LectureMantant {
	 public double lireMontant(String valeur) {

	        try {

	            double montant = Double.parseDouble(valeur);

	            if (montant < 0) {
	                throw new IllegalArgumentException("Montant negatif interdit");
	            }

	            return montant;

	        } catch (NumberFormatException e) {

	            System.out.println("Erreur : valeur non numerique");

	        } catch (IllegalArgumentException e) {

	            System.out.println(e.getMessage());
	        }

	        return 0;
	    }

}
