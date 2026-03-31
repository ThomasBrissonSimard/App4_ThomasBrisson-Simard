package app;

import Utile.EntreeUtilisateur;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class CircuitUserInterface {
    public static final char CHAR_RES = 'Ω';

    public static final char CHAR_RECOMMANCER = 'R';
    public static final char CHAR_QUITTER = 'Q';
    public static final String STRING_RECOMMANCER = "Tester un autre fichier : Relance le cycle de sélection.";
    public static final String STRING_QUITTER = "Quitter : Ferme proprement l'application avec un message de confirmation.";


    String[] names;

    public CircuitUserInterface(ArrayList<String> nameJsom) {

        names = new String[nameJsom.size()];
        for (int i = 0; i < nameJsom.size(); i++) {
            names[i] = nameJsom.get(i);
        }
    }

    public boolean recommancer() {
        char c;
        String q ="["+CHAR_RECOMMANCER+"] "+STRING_RECOMMANCER+
                "\n"+"["+CHAR_QUITTER+"] "+STRING_QUITTER;
        try {
            c = Character.toUpperCase(EntreeUtilisateur.lireChar(q));
        }catch (IllegalArgumentException e) {
            System.out.println("Entrée un caractère valid!");
            c = '0';
        }

        switch (c) {
            case CHAR_RECOMMANCER:
                return true;

            case CHAR_QUITTER:
                return false;

            default:
                System.out.println("Entrée un choix valide! ( "+CHAR_RECOMMANCER+", "+CHAR_QUITTER+" )");
                return recommancer();

        }
    }

    public int choisirJson() {
        for (int i = 0; i < this.names.length;i++) {
            System.out.println( "["+i+"] "+this.names[i]);
        }
       return EntreeUtilisateur.lireInt("");
    }

    public void afficherResistance(double res) {
        System.out.println("La résistance équivalente est de : "+formatNombreDec(res)+" "+CHAR_RES);
    }

    private String formatNombreDec(double n) {
        DecimalFormat df = new DecimalFormat("0.00");
        return df.format(n);
    }

}
