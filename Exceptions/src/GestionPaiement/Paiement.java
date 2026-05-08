package GestionPaiement;
import java.util.*;
public class Paiement {
	
	
	
	public static double  effectuerPaiement(double montant, double solde) {
		if(montant<=0) {
			throw  new IllegalArgumentException(" le montant doit etre >= 0, le montant est : "+montant);
		}
		else if(montant >solde) {
			throw new IllegalStateException("le montant doit etre <= au solde , le solde est : "+solde);
		}else {
			solde -= montant;
			System.out.println("le paiment bien effectuer , il vous reste : "+solde);
		}
		
		return solde;
		
	}
	public static double lireMontant(String valeur) throws NumberFormatException, IllegalArgumentException{
		double m=-1;
		//try {
			m=Double.parseDouble(valeur);
			if(m<0) {
				throw  new IllegalArgumentException ("le montant ne oit pas etre negatif "+m);
			}else {
				System.out.println("Conversion réussie : " + m + " DH");

			}
	        return m;
		//}//catch(Exception e) {
			//System.out.println(e);
		//}
		//return m;
	} 
	
	public static  double lireTransaction(double[] tab, int index) {
		return tab[index];
	}
	
	public static void main(String []args) {
		double solde=5000.0;
		
		Scanner s=new Scanner(System.in);
		 
		 System.out.println("1 ere test :");
		 
		 try {
			 	System.out.println("essayer de faire un nombre positive et valide");
			 	String m=s.nextLine();
			 	double montant;
			 	montant = lireMontant(m);
			 	effectuerPaiement(montant,solde);
		 }catch(NumberFormatException e){
			 System.out.println(e);
		 }catch( IllegalArgumentException e) {
			 System.out.println(e);
			 
		 }catch(IllegalStateException e) {
			 System.out.println(e);
			 
		 }finally {
	            System.out.println("Fin de la transaction");
	     }
	
		 System.out.println("2 eme test :");
		 
		 try {
			 	System.out.println("essayer de faire un nombre negatif");
			 	String m=s.nextLine();
			 	double montant=lireMontant(m);
			 	effectuerPaiement(montant,solde);
		 }catch(NumberFormatException e){
			 System.out.println(e);
		 }catch( IllegalArgumentException e) {
			 System.out.println(e);
			 
		 }catch(IllegalStateException e) {
			 System.out.println(e);
		 } finally {
	            System.out.println("Fin de la transaction");
	        }
		 System.out.println("3 eme test :");
		 try {
			 	System.out.println("essayer de faire un nombre > 10000.0");
			 	String m=s.nextLine();
			 	double montant=lireMontant(m);
			 	effectuerPaiement(montant,solde);
		 }catch(NumberFormatException e){
			 System.out.println(e);
		 }catch( IllegalArgumentException e) {
			 System.out.println(e);
			 
		 }catch(IllegalStateException e) {
			 System.out.println(e);
		 } finally {
	            System.out.println("Fin de la transaction");
	        }
		 System.out.println("TESTS DE LA MÉTHODE lireTransaction \n");
	        
	        // Test 1 : Tableau valide avec index valide
	        System.out.println(" Test 1 : Tableau valide, index valide ");
	        double[] transactions1 = {100.0, 250.0, 300.0, 150.0, 200.0};
	        try {
	            	double valeur = lireTransaction(transactions1, 2);
	            	System.out.println("✓ Transaction à l'index 2 : " + valeur + " DH");
	        } catch(ArrayIndexOutOfBoundsException e) {
	            System.out.println(e.getMessage());
	        } catch(NullPointerException e) {
	            System.out.println(" ERREUR : Tableau non initialisé !");
	        }
	        
	        System.out.println("\n Test 2 : Tableau valide, index invalide (hors limites) ");
	        double[] transactions2 = {100.0, 250.0, 300.0};
	        try {
	            int index = 5;  // Index invalide (taille = 3, max = 2)
	            double valeur = lireTransaction(transactions2, index);
	            System.out.println("Transaction à l'index " + index + " : " + valeur + " DH");
	        } catch(ArrayIndexOutOfBoundsException e) {
	          
	            System.out.println( e.getMessage());
	           
	        } catch(NullPointerException e) {
	            System.out.println("✗ ERREUR : Tableau non initialisé !");
	        }
	        
	        
			 
		 }
	}

