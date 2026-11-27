import java.util.*;

public class Ma_ListeNumTel implements ListeNumTel {
    private List<NumTel> numeros;

    public Ma_ListeNumTel(NumTel num) {
        numeros = new ArrayList<>();
        numeros.add(num);
    }

    public boolean ajouter(int index, NumTel num) {
        if (!numeros.contains(num)) {
            numeros.add(index, num);
            return true;
        }
        return false;
    }

    public boolean ajouterDebut(NumTel num) {
        return ajouter(0, num);
    }

    public boolean ajouterFin(NumTel num) {
        if (!numeros.contains(num)) {
            numeros.add(num);
            return true;
        }
        return false;
    }

    public boolean contientNumero(int num) {
        return numeros.stream().anyMatch(n -> n.getNumero() == num);
    }

    public int nbNumeros() {
        return numeros.size();
    }

    public NumTel numero(int i) {
        if (i < numeros.size()) return numeros.get(i);
        return null;
    }

    public NumTel premierNumero() {
        return numeros.get(0);
    }

    public boolean retirer(int num) {
        if (numeros.size() > 1) {
            return numeros.removeIf(n -> n.getNumero() == num);
        }
        return false;
    }

    public String toString() {
        return numeros.toString();
    }

    public Iterator<NumTel> iterator() {
        return numeros.iterator();
    }
}
