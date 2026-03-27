package electronique;

import java.util.ArrayList;
import java.util.List;

public abstract class Circuit extends Composant {
    protected final List<Composant> composants;

    public Circuit(List<Composant> composants) {
        this.composants = composants;
    }
}
