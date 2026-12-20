package exercice4;

public class Exercice4 {
    public static void main(String[] args) {
        Livre l1 = new Livre("La Boite a merveilles", "Sefrioui", 1954);
        Livre l2 = new Livre("Initiation a la POO", "Berka");
        Livre l3 = new Livre();
        Livre l4 = new Livre("Clean Code", "Martin", 2008);

        l1.afficher();
        l2.afficher();
        l3.afficher();
        l4.afficher();
    }
}
