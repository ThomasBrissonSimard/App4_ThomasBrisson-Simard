package electronique;

import java.util.List;

public class CircuitParallele extends Circuit {

    public CircuitParallele(List<Composant> composants) {
        super(composants);
    }

    @Override
    public double calculerResistance() {
        double resistanceFraction = 0;
        double resistanceComposant;
        for (Composant composant : composants) {
            resistanceComposant =composant.calculerResistance();
            if (resistanceComposant != 0) {
                resistanceFraction += 1/composant.calculerResistance();
            }

        }
        return 1/resistanceFraction;
    }
}
