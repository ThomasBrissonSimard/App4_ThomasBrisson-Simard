package app;

import electronique.Circuit;
import electronique.CircuitParallele;
import electronique.Composant;
import electronique.Resistance;

import java.util.ArrayList;
import java.util.List;

public class CircuitApp {

  public void main(String[] args) {
        Composant composant1 = new Resistance(10000);
        Composant composant2 = new Resistance(2000);
        Composant composant3 = new Resistance(1000);
    List<Composant> composants = new ArrayList<>();
    composants.add(composant1);
    composants.add(composant2);
    composants.add(composant3);
    Circuit circuit = new CircuitParallele(composants);
    System.out.println(circuit.calculerResistance());
  }
}

