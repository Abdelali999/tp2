package exercice6;

public class Livre {
    public static int nombreLivres = 0;

    private final String titre;
    private final String auteur;
    private final int annee;
    private final int numero;
    private boolean disponible;

    public Livre(String titre, String auteur, int annee) {
        this.titre = titre;
        this.auteur = auteur;
        this.annee = annee;
        this.disponible = true;

        nombreLivres++;
        this.numero = nombreLivres;
    }

    public void afficher() {
        System.out.println("#" + numero + " " + titre + " - " + auteur + " (" + annee + ")");
    }
}
