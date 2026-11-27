import java.util.*;

public class Mon_Annuaire implements Annuaire {
    private Map<Personne, ListeNumTel> annuaire;

    public Mon_Annuaire() {
        annuaire = new HashMap<>();
    }

    public boolean ajouterEntree(Personne p, ListeNumTel nums) {
        if (!annuaire.containsKey(p)) {
            annuaire.put(p, nums);
            return true;
        }
        return false;
    }

    public void ajouterNumeroDebut(Personne p, NumTel n) {
        if (annuaire.containsKey(p)) annuaire.get(p).ajouterDebut(n);
    }

    public void ajouterNumeroFin(Personne p, NumTel n) {
        if (annuaire.containsKey(p)) annuaire.get(p).ajouterFin(n);
    }

    public ListeNumTel numeros(Personne p) {
        return annuaire.get(p);
    }

    public NumTel premierNumero(Personne p) {
        if (!annuaire.containsKey(p)) return null;
        return annuaire.get(p).premierNumero();
    }

    public void supprimer(Personne p) {
        annuaire.remove(p);
    }

    public void supprimer(Personne p, int n) {
        if (annuaire.containsKey(p)) annuaire.get(p).retirer(n);
    }

    public Iterator<Personne> personnes() {
        return annuaire.keySet().iterator();
    }

    public void afficher() {
        for (Personne p : annuaire.keySet()) {
            System.out.println(p + " : " + annuaire.get(p));
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Personne p : annuaire.keySet()) {
            sb.append(p).append(" : ").append(annuaire.get(p)).append("\n");
        }
        return sb.toString();
    }

    public Set<Personne> entreesPourChaine(String s1) {
        Set<Personne> res = new HashSet<>();
        for (Personne p : annuaire.keySet()) {
            if (p.getNom().startsWith(s1)) res.add(p);
        }
        return res;
    }
}
