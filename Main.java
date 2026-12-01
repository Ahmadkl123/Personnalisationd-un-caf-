// 7. Classe Main pour les 5 combinaisons demandées
public class Main {
    private static void afficherBoisson(String titre, Boisson boisson) {
        System.out.println(titre + " -> " + boisson.description() + " | Prix : " + boisson.cout() + " DH");
    }

    public static void main(String[] args) {
        // 1. Café simple (10 DH)
        Boisson b1 = new Cafe();
        afficherBoisson("1. Café simple", b1);

        // 2. Café avec lait (12 DH)
        Boisson b2 = new Lait(new Cafe());
        afficherBoisson("2. Café avec lait", b2);

        // 3. Café avec chocolat (13 DH)
        Boisson b3 = new Chocolat(new Cafe());
        afficherBoisson("3. Café avec chocolat", b3);

        // 4. Café avec lait et chocolat (15 DH)
        Boisson b4 = new Chocolat(new Lait(new Cafe()));
        afficherBoisson("4. Café avec lait et chocolat", b4);

        // 5. Café avec lait, chocolat et sucre (16 DH)
        Boisson b5 = new Sucre(new Chocolat(new Lait(new Cafe())));
        afficherBoisson("5. Café avec lait, chocolat et sucre", b5);
    }
}