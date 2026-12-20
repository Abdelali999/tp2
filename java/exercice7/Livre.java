package exercice7;

public class Livre {
    private final String titre;
    private final String auteur;
    private final int annee;
    private boolean disponible;

    public Livre(String titre, String auteur, int annee) {
        this.titre = titre;
        this.auteur = auteur;
        this.annee = annee;
        this.disponible = true;
    }

    public Livre(Livre autre) {
        this(autre.titre, autre.auteur, autre.annee);
    }

    public void emprunter() {
        disponible = false;
    }

    public void afficher() {
        String etat = disponible ? "disponible" : "emprunte";
        System.out.println(titre + " - " + auteur + " (" + annee + ") : " + etat);
    }
}
