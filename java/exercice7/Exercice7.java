package exercice7;

public class Exercice7 {
    public static void main(String[] args) {
        Livre original = new Livre("Clean Code", "Martin", 2008);
        Livre meme = original;
        Livre copie = new Livre(original);

        copie.emprunter();
        System.out.println("Apres copie.emprunter() :");
        System.out.print("  original : ");
        original.afficher();
        System.out.print("  copie    : ");
        copie.afficher();

        meme.emprunter();
        System.out.println("Apres meme.emprunter() :");
        System.out.print("  original : ");
        original.afficher();

        System.out.println(meme == original);
        System.out.println(copie == original);
    }
}
