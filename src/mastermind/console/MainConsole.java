/**
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.console;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import mastermind.modele.Combinaison;
import mastermind.modele.Essai;
import mastermind.modele.*;

/**
 *
 * @author roela
 */
public class MainConsole {
        
    static void afficherLigne(int numero, Essai essai) {
    String pions = "";
    for (int i = 0; i < 4; i++) {
        String code = (essai == null) ? "." : essai.getProposition().couleurA(i);
        pions += code;
        if (i < 3) pions += " ";
    }

    String bp = (essai == null) ? "-"
            : String.valueOf(essai.getResultat().getBienPlaces());
    String mp = (essai == null) ? "-"
            : String.valueOf(essai.getResultat().getMalPlaces());

    System.out.printf("%5d   %-11s %3s %3s%n", numero, pions, bp, mp);
}

    public static void main(String[] args) {
        Combinaison secret = new Combinaison("RBRV");
        ArrayList<Essai> essais = new ArrayList<>();

        String[] codes = {"JJOO", "RRRR", "BRRR"};
        for (String code : codes) {
            Combinaison proposition = new Combinaison(code);
            Resultats resultat = Evaluateur.evaluer(secret, proposition);
            essais.add(new Essai(proposition, resultat));
        }

        Essai deuxieme = essais.get(1);
        System.out.println("Deuxieme ligne : "
                + deuxieme.getProposition().getCode() + " / "
                + deuxieme.getResultat().getBienPlaces() + " / "
                + deuxieme.getResultat().getMalPlaces());
        System.out.println();

        System.out.printf("%5s   %-11s %3s %3s%n", "Essai", "Proposition", "BP", "MP");
        for (int i = 0; i < 10; i++) {
            Essai e = (i < essais.size()) ? essais.get(i) : null;
            afficherLigne(i + 1, e);
        }
    }
    }
