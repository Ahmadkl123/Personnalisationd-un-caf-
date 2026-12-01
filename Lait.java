// 5 & 6. Décorateurs concrets (cohérents avec l'exemple : 10 + 2 = 12, + 3 = 15, + 1 = 16 DH)
public class Lait extends DecorateurBoisson {
    private final double supplement = 2.0;

    public Lait(Boisson boisson) {
        super(boisson);
    }

    @Override
    public String description() {
        return boisson.description() + " avec lait";
    }

    @Override
    public double cout() {
        return boisson.cout() + supplement;
    }
}