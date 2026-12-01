public class Chocolat extends DecorateurBoisson {
    private final double supplement = 3.0;

    public Chocolat(Boisson boisson) {
        super(boisson);
    }

    @Override
    public String description() {
        return boisson.description() + " et chocolat";
    }

    @Override
    public double cout() {
        return boisson.cout() + supplement;
    }
}
