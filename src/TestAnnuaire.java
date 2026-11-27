
public class TestAnnuaire {

    public static void main(String[] args) {
        Annuaire an = new Mon_Annuaire();

        Personne p1 = new Personne(Personne.MLLE, "LEONAR", "Mereo");
        an.ajouterEntree(p1, new Ma_ListeNumTel(new NumTel(151171, 'D')));

        an.ajouterEntree(new Personne(Personne.MR, "ROBERT", "Paul"),
                new Ma_ListeNumTel(new NumTel(151170, 'P')));

        an.ajouterEntree(new Personne(Personne.MR, "SUN", "Jinwoo"),
                new Ma_ListeNumTel(new NumTel(146761, 'P')));

        an.ajouterEntree(new Personne(Personne.MR, "PENDRAGON", "Arthur"),
                new Ma_ListeNumTel(new NumTel(140361, 'P')));

        System.out.println("------------------------------");
        System.out.println(an);
        System.out.println("------------------------------");

        System.out.println("numéros de " + p1);
        System.out.println(an.numeros(p1));

        Personne p2 = new Personne(Personne.MR, "DUPONT", "Jean");
        System.out.println("numéros de " + p2);
        System.out.println(an.numeros(p2));
    }
}
