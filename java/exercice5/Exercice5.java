package exercice5;

public class Exercice5 {
    public static void main(String[] args) {
        Livre l1 = new Livre("La Boite a merveilles", "Sefrioui", 1954);
        l1.afficher();

        try {
            Livre l2 = new Livre("Le Passe simple", "Chraibi", 3054);
            l2.afficher();
        } catch (IllegalArgumentException e) {
            System.out.println("Livre refuse : " + e.getMessage());
        }

        try {
            Livre l2 = new Livre("", "Chraibi", 1954);
            l2.afficher();
        } catch (IllegalArgumentException e) {
            System.out.println("Livre refuse : " + e.getMessage());
        }
    }
}
