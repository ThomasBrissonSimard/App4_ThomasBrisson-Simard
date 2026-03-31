package app;

import electronique.Circuit;
import electronique.CircuitParallele;
import electronique.Composant;
import electronique.Resistance;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import Utile.EntreeUtilisateur;

public class CircuitApp {

    public static final char fSep = File.separatorChar;

    public static final String pathIn =  System.getProperty("user.dir")  + fSep + "src" + fSep + "donnees"+fSep+"fichiers_json";

    private static ArrayList<String> listJson;
    private static ArrayList<String> nameJson;

  public void main(String[] args) {
      boolean appRunning = true;
      boolean choosing;
      String pathJson;

      while (appRunning) {
          pathJson =null;
          listJson = new ArrayList<>();
          nameJson = new ArrayList<>();
          //Scan de Json
          try {


                File folder = new File(pathIn);
                if (folder.isDirectory()) {
                    for (File fichier  : folder.listFiles()) {
                        listJson.add(fichier.getPath());
                        nameJson.add(fichier.getName());
                    }
                }


          }catch (NullPointerException e) {
              System.out.println(e.getMessage());
          }

          CircuitUserInterface userInterface = new CircuitUserInterface(nameJson);
          choosing = true;
          while (choosing) {
              try {
                  int choix = userInterface.choisirJson();

                  pathJson = listJson.get(choix);

                  choosing = false;
              }catch (NumberFormatException e) {
                  System.out.println("Entrée un nombre valid!");


              }
              catch (IndexOutOfBoundsException e) {
                  System.out.println("Entré un nombre valid entre 0 et "+(listJson.size()-1)+"!");


              }
          }
            Composant circuit = CircuitBuilder.construireCircuit(pathJson);

          userInterface.afficherResistance(circuit.calculerResistance());

          appRunning = userInterface.recommancer();
      }



  }
}

