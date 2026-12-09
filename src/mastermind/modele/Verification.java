/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

import java.util.Random;

/**
 *
 * @author guill
 */
public class Verification {
      static void tester(String secret, String prop) {
        Resultats r = Evaluateur.evaluer(new Combinaison(secret), new Combinaison(prop));
        System.out.println(secret + " / " + prop + " -> "
                + r.getBienPlaces() + " BP, " + r.getMalPlaces() + " MP");
    }

    static void afficher(Essai e) {
        System.out.println(e.getProposition().getCode() + " "
                + e.getResultat().getBienPlaces() + " " + e.getResultat().getMalPlaces());
    }

    public static void main(String[] args) {
        // J1
        System.out.println(Combinaison.COULEURS.indexOf("X"));          // -1
        System.out.println(Combinaison.estValide("r b r v"));           // true
        System.out.println(Combinaison.estValide("RBR"));               // false
        Combinaison c = new Combinaison(Combinaison.normaliser("r b r v"));
        System.out.println(c.couleurA(0) + c.couleurA(1) + c.couleurA(2) + c.couleurA(3)); // RBRV
        System.out.println(Combinaison.tirer(new Random(12)).getCode()
                .equals(Combinaison.tirer(new Random(12)).getCode()));  // true

        // J2
        tester("RBRV", "RBRV"); // 4 0
        tester("RBRV", "JJOO"); // 0 0
        tester("RBRV", "RRRR"); // 2 0
        tester("RBRV", "BRRR"); // 1 2
        tester("RBRV", "BRVR"); // 0 4
        tester("RBVJ", "BBOO"); // 1 0
        tester("RRBB", "BBRR"); // 0 4
        tester("RRRR", "RBBB"); // 1 0
        tester("RBVJ", "RBVM"); // 3 0

        // J3 + J4
        Partie p = new Partie(new Combinaison("RBRV"));
        System.out.println(p.getSecretRevele());                        // ? ? ? ?
        System.out.println(p.proposer("XYZ") + " " + p.getNombreEssais());     // false 0
        System.out.println(p.proposer("b r r r") + " " + p.getNombreEssais()); // true 1
        afficher(p.getEssai(0));                                        // BRRR 1 2

        Partie g = new Partie(new Combinaison("RBRV"));
        for (int i = 0; i < 9; i++) g.proposer("JJOO");
        g.proposer("RBRV");
        System.out.println(g.getEtat() + " " + g.getNombreEssais() + " " + g.getSecretRevele()); // gagnee 10 RBRV
        System.out.println(g.proposer("JJOO") + " " + g.getNombreEssais());   // false 10

        Partie d = new Partie(new Combinaison("RBRV"));
        for (int i = 0; i < 10; i++) d.proposer("JJOO");
        System.out.println(d.getEtat() + " " + d.getNombreEssais() + " " + d.getSecretRevele()); // perdue 10 RBRV
        afficher(d.getEssai(0));                                        // JJOO 0 0
        afficher(d.getEssai(9));                                        // JJOO 0 0
    }
    
}

