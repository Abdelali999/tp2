package exercice2;

public class Exercice2 {
    public static void main(String[] args) {
        Livre l1 = new Livre("La Boite a merveilles", "Sefrioui", 1954);
        Livre l2 = new Livre("Le Passe simple", "Chraibi", 1954);
        Livre l3 = new Livre("Clean Code", "Martin", 2008);

        l2.emprunter();
        l1.afficher();
        l2.afficher();
        l3.afficher();
    }
}
