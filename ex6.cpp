#include <iostream>
#include <string>
using namespace std;

class Livre {
private:
    string titre;
    string auteur;
    int annee;
    bool disponible;
    int numero;

public:
    static int nombreLivres;

    Livre(string t, string a, int an) {
        titre = t;
        auteur = a;
        annee = an;
        disponible = true;
        nombreLivres++;
        numero = nombreLivres;
    }

    void afficher() {
        cout << "#" << numero << " " << titre << " - " << auteur
             << " (" << annee << ")" << endl;
    }
};

int Livre::nombreLivres = 0;

int main() {
    cout << "Livres crees : " << Livre::nombreLivres << endl;

    Livre l1("La Boite a merveilles", "Sefrioui", 1954);
    Livre l2("Le Passe simple", "Chraibi", 1954);
    Livre l3("Clean Code", "Martin", 2008);

    l1.afficher();
    l2.afficher();
    l3.afficher();
    cout << "Livres crees : " << Livre::nombreLivres << endl;
    return 0;
}
