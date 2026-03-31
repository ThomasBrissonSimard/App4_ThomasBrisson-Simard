package Utile;

import java.util.Scanner;

public class EntreeUtilisateur {

    public static String lireString(String q) {
        Scanner lecteur = new Scanner(System.in);

        System.out.println(q);
        return lecteur.next();



    }

    public static int lireInt(String q) {
        String entree = lireString(q);
        return Integer.parseInt(entree);
    }

    public static char lireChar(String q) {

        String entree = lireString(q);
        if (entree.length() ==1) {
            return entree.charAt(0);
        }
        throw new IllegalArgumentException("Ce n'est pas un caractère : \""+entree+ "\"");
    }

}
