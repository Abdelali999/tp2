package exercice5;

public class Livre {
    private final String titre;
    private final String auteur;
    private final int annee;
    private boolean disponible;

    public Livre(String titre, String auteur, int annee) {
        if (titre == null || titre.isEmpty()) {
            throw new IllegalArgumentException("le titre est vide");
        }
        if (annee < 1450 || annee > 2026) {
            throw new IllegalArgumentException("annee impossible : " + annee);
        }

        this.titre = titre;
        this.auteur = auteur;
        this.annee = annee;
        this.disponible = true;
    }

    public void afficher() {
        String etat = disponible ? "disponible" : "emprunte";
        System.out.println(titre + " - " + auteur + " (" + annee + ") : " + etat);
    }
}
