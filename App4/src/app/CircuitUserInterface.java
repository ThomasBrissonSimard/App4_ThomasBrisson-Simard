package app;

import Utile.EntreeUtilisateur;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class CircuitUserInterface {
    public static final char CHAR_RES = 'Ω';

    public static final char CHAR_RECOMMENCER = 'R';
    public static final char CHAR_QUITTER = 'Q';
    public static final char CHAR_CONFIRM = 'C';
    public static final char CHAR_DENY = 'D';
    public static final String STRING_RECOMMANCER = "Tester un autre fichier : Relance le cycle de sélection.";
    public static final String STRING_QUITTER = "Quitter : Ferme proprement l'application avec un message de confirmation.";
    public static final String STRING_CONFIRM = "Confirmer";
    public static final String STRING_DENY = "Annuler";

    String[] names;

    public CircuitUserInterface(ArrayList<String> nameJsom) {

        names = new String[nameJsom.size()];
        for (int i = 0; i < nameJsom.size(); i++) {
            names[i] = nameJsom.get(i);
        }
    }

    public boolean recommencer() {

        String q ="["+ CHAR_RECOMMENCER +"] "+STRING_RECOMMANCER+
                "\n"+"["+CHAR_QUITTER+"] "+STRING_QUITTER;
        char c =choixUtilisateur(q);

        switch (c) {
            case CHAR_RECOMMENCER:
                return true;

            case CHAR_QUITTER:
                if (confirmer()) {
                    return false;
                }
                return recommencer();

            default:
                System.out.println("Entrez un choix valide! ( "+ CHAR_RECOMMENCER +", "+CHAR_QUITTER+" )");
                return recommencer();

        }
    }

    public boolean confirmer() {

        String q ="["+ CHAR_CONFIRM +"] "+STRING_CONFIRM+
                "\n"+"["+CHAR_DENY+"] "+STRING_DENY;
        char c =choixUtilisateur(q);

        switch (c) {
            case CHAR_CONFIRM:
                return true;

            case CHAR_DENY:
                return false;

            default:
                System.out.println("Entrez un choix valide! ( "+ CHAR_RECOMMENCER +", "+CHAR_QUITTER+" )");
                return confirmer();

        }
    }

    public char choixUtilisateur(String q) {
        try {
           return Character.toUpperCase(EntreeUtilisateur.lireChar(q));
        }catch (IllegalArgumentException e) {
            System.out.println("Entrez un caractère valide!");
           return '0';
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
