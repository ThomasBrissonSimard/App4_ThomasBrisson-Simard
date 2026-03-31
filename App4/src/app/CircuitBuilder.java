package app;


import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import electronique.*;

import java.io.*;
import java.util.ArrayList;


public class CircuitBuilder {



    public static Composant construireCircuit(String pathIn) {

        Composant composant;
        ObjectMapper mapper = new ObjectMapper();


        try {


            JsonNode donneesCircuit = mapper.readTree(new File(pathIn));

            JsonNode noeudComposant = donneesCircuit.get("circuit");

            composant = lireComposant(noeudComposant);

            return composant;

        } catch (IOException e) {

            System.err.println("Erreur de lecture : " + e.getMessage());

        }
        return null;

    }

    private static Composant lireComposant(JsonNode noeudComposant) {

        Composant composant;
        String type = noeudComposant.get("type").asText();
        ArrayList<Composant> composants;
        JsonNode noeudComposants;
        switch (type) {
            case ("serie"):
                composants = new ArrayList<>();
                noeudComposants = noeudComposant.get("composants");
                for (JsonNode noeudEnfant : noeudComposants) {


                    Composant compsosantEnfant = lireComposant(noeudEnfant);
                    composants.add(compsosantEnfant);


                }

                composant = new CircuitSerie(composants);
                break;
            case ("parallele"):
                composants = new ArrayList<>();
                noeudComposants = noeudComposant.get("composants");
                for (JsonNode noeudEnfant : noeudComposants) {


                    Composant compsosantEnfant = lireComposant(noeudEnfant);
                    composants.add(compsosantEnfant);


                }

                composant = new CircuitParallele(composants);

                break;
            case ("resistance"):
                composant = new Resistance(Double.parseDouble(noeudComposant.get("valeur").asText()));
                break;
            default:
                return null;

        }


        return composant;
    }

}

