// 2. Composant concret (café simple : 10 DH par défaut)
public class Cafe implements Boisson {
    private final String nom;
    private final double prix;

    public Cafe() {
        this("Café", 10.0);
    }

    public Cafe(String nom, double prix) {
        this.nom = nom;
        this.prix = prix;
    }

    @Override
    public String description() {
        return nom;
    }

    @Override
    public double cout() {
        return prix;
    }
}