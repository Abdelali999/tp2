#include <iostream>
#include <string>
using namespace std;

class Livre {
private:
    string titre;
    string auteur;
    int annee;
    bool disponible;

public:
    Livre(string t, string a, int an) {
        titre = t;
        auteur = a;
        annee = an;
        disponible = true;
    }

    Livre() {
        titre = "Sans titre";
        auteur = "Inconnu";
        annee = 2026;
        disponible = true;
    }

    Livre(string t, string a) {
        titre = t;
        auteur = a;
        annee = 2026;
        disponible = true;
    }

    void afficher() {
        cout << titre << " - " << auteur << " (" << annee << ")";
        if (disponible) {
            cout << " : disponible" << endl;
        } else {
            cout << " : emprunte" << endl;
        }
    }
};

int main() {
    Livre l1("La Boite a merveilles", "Sefrioui", 1954);
    Livre l2("Initiation a la POO", "Berka");
    Livre l3;

    l1.afficher();
    l2.afficher();
    l3.afficher();
    return 0;
}
