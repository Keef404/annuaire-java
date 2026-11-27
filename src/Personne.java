import java.util.Objects;

public class Personne {
    public static final char MR = 'M';
    public static final char MLLE = 'L';
    public static final char MME = 'F';

    private char civilite;
    private String nom;
    private String prenom;

    public Personne(char civilite, String nom, String prenom) {
        this.civilite = civilite;
        this.nom = nom;
        this.prenom = prenom;
    }

    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }

    @Override
    public String toString() {
        String civ = switch (civilite) {
            case MR -> "M.";
            case MLLE -> "Mlle";
            case MME -> "Mme";
            default -> "";
        };
        return civ + " " + prenom + " " + nom;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Personne personne = (Personne) o;
        return civilite == personne.civilite && nom.equals(personne.nom) && prenom.equals(personne.prenom);
    }

    @Override
    public int hashCode() {
        return Objects.hash(civilite, nom, prenom);
    }
}
