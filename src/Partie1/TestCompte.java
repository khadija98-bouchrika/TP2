package Partie1;

public class TestCompte {

    public static void main(String[] args) {

        CompteBancaire c1 = new CompteBancaire("Khadija", 1000, 200);
        CompteBancaire c2 = new CompteBancaire("Ali", 500, 100);

        c1.afficher();
        c2.afficher();

        c1.deposer(200);
        c1.retirer(50);
        c1.virementVers(c2, 100);

        System.out.println("Après opérations:");
        c1.afficher();
        c2.afficher();
    }
}



