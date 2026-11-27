import java.util.Iterator;

public interface ListeNumTel extends Iterable<NumTel> {
    boolean ajouter(int index, NumTel num);
    boolean ajouterDebut(NumTel num);
    boolean ajouterFin(NumTel num);
    boolean contientNumero(int num);
    int nbNumeros();
    NumTel numero(int i);
    NumTel premierNumero();
    boolean retirer(int num);
    String toString();
    Iterator<NumTel> iterator();
}
