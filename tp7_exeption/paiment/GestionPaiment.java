package tp7_exeption.paiment;

public class GestionPaiment {

	    public double effectuerPaiement(double montant, double solde) {

	        if (montant <= 0) {
	            throw new IllegalArgumentException("Le montant doit être positif");
	        }

	        if (montant > solde) {
	            throw new ArithmeticException("Solde insuffisant");
	        }

	        return solde - montant;
	    }

}
