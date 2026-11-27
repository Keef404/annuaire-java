import java.util.Objects;

public class NumTel {
    private int numero;
    private char code;

    public NumTel(int numero, char code) {
        this.numero = numero;
        this.code = code;
    }

    public int getNumero() { return numero; }

    @Override
    public String toString() {
        return numero + "(" + code + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof NumTel)) return false;
        NumTel n = (NumTel) o;
        return numero == n.numero;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numero);
    }
}
