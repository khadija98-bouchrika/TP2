package Partie2;
import Partie1.CompteBancaire;
public class TestBanque {
	public static void main(String[] args) {
		Banque b=new Banque("ettjari",5);
		CompteBancaire c1=new CompteBancaire("Maroua",1000,200);
		CompteBancaire c2=new CompteBancaire("Mustapha.",1000,200);
		b.ajouterCompte(c1);
		b.ajouterCompte(c2);
		System.out.println("listes des comptes:");
		b.afficherTous();
	}
}



