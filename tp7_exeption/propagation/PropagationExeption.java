package tp7_exeption.propagation;

public class PropagationExeption {
	 public double lireMontant(String valeur)
	            throws NumberFormatException, IllegalArgumentException {

	        double montant = Double.parseDouble(valeur);

	        if (montant < 0) {
	            throw new IllegalArgumentException("Montant negatif interdit");
	        }

	        return montant;
	    }
}
