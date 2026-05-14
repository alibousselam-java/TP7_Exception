package tp7_exeption.main;

import tp7_exeption.paiment.GestionPaiment;
import tp7_exeption.conversion.LectureMantant;
import tp7_exeption.propagation.PropagationExeption;
import tp7_exeption.transaction.GestionTransaction;

public class main {

	public static void main(String[] args) {	

		GestionPaiment gp = new GestionPaiment();
        try {
            double nouveauSolde = gp.effectuerPaiement(200, 1000);
            System.out.println("Nouveau solde : " + nouveauSolde);

        } catch (IllegalArgumentException e) {
            System.out.println("Erreur montant : " + e.getMessage());

        } catch (ArithmeticException e) {
            System.out.println("Erreur paiement : " + e.getMessage());

        } finally {
            System.out.println("Fin de la transaction");
        }


        

        LectureMantant lm = new LectureMantant();
        double montant = lm.lireMontant("150");
        System.out.println("Montant lu : " + montant);

  
        
        
        PropagationExeption pe = new PropagationExeption();

        try {
            double m = pe.lireMontant("-50");
            System.out.println("Montant : " + m);

        } catch (NumberFormatException e) {
            System.out.println("Erreur : valeur invalide");

        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        

        GestionTransaction gt = new GestionTransaction();
        double[] transactions = {100, 200, 300};
        try {
            double t = gt.lireTransaction(transactions, 1);
            System.out.println("Transaction : " + t);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Indice invalide");

        } catch (NullPointerException e) {
            System.out.println("Tableau non initialise");
        }
    }
		

}

