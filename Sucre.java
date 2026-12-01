public class Sucre extends DecorateurBoisson {
    private final double supplement = 1.0;

    public Sucre(Boisson boisson) {
        super(boisson);
    }

    @Override
    public String description() {
        return boisson.description() + " et sucre";
    }

    @Override
    public double cout() {
        return boisson.cout() + supplement;
    }
}
