// 3 & 4. Décorateur abstrait implémentant Boisson et contenant une Boisson
public abstract class DecorateurBoisson implements Boisson {
    protected final Boisson boisson;

    public DecorateurBoisson(Boisson boisson) {
        this.boisson = boisson;
    }

    @Override
    public String description() {
        return boisson.description();
    }

    @Override
    public double cout() {
        return boisson.cout();
    }
}   