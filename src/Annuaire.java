import java.util.Iterator;

public interface Annuaire {
    void afficher();
    boolean ajouterEntree(Personne p, ListeNumTel nums);
    void ajouterNumeroDebut(Personne p, NumTel n);
    void ajouterNumeroFin(Personne p, NumTel n);
    ListeNumTel numeros(Personne p);
    NumTel premierNumero(Personne p);
    void supprimer(Personne p);
    void supprimer(Personne p, int n);
    String toString();
    Iterator<Personne> personnes();
    java.util.Set<Personne> entreesPourChaine(String s1);
}
