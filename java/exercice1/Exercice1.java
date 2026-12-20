package exercice1;

public class Exercice1 {
    public static void main(String[] args) {
        Livre livreVide = new Livre();
        System.out.println("Annee par defaut : " + livreVide.annee);

        Livre l1 = new Livre();
        l1.titre = "La Boite a merveilles";
        l1.auteur = "Sefrioui";
        l1.annee = 1954;

        Livre l2 = new Livre();
        l2.titre = "Le Passe simple";
        l2.auteur = "Chraibi";
        l2.annee = 1954;

        Livre l3 = new Livre();
        l3.titre = "Clean Code";
        l3.auteur = "Martin";
        l3.annee = 2008;

        afficher(l1);
        afficher(l2);
        afficher(l3);
    }

    private static void afficher(Livre livre) {
        System.out.println(livre.titre + " - " + livre.auteur + " (" + livre.annee + ")");
    }
}
