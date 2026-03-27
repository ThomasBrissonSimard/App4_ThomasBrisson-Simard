package electronique;

public class Resistance extends Composant {

    double resistance;

   public Resistance(double r) {
        super();
        resistance = r;
    }
    @Override
    public double calculerResistance() {
        return this.resistance;
    }
}
