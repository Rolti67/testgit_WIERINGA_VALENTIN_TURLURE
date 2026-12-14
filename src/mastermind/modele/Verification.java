/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

import java.util.ArrayList;
import java.util.Random;

/**
 *
 * @author guill
 */
public class Verification {
        static void tester(String secret, String prop) {
        Resultat r = Evaluateur.evaluer(new Combinaison(secret), new Combinaison(prop));
        System.out.println(secret + " / " + prop + " -> "
                + r.getBienPlaces() + " BP, " + r.getMalPlaces() + " MP");
    }

    static void afficher(Essai e) {
        System.out.println(e.getProposition().getCode() + " "
                + e.getResultat().getBienPlaces() + " "
                + e.getResultat().getMalPlaces());
    }

    public static void main(String[] args) {

        // ===== J1 (page 8) =====
        System.out.println("-- J1 : couleurs (R, M, 1, 5, -1)");
        System.out.println(Combinaison.COULEURS.charAt(0));
        System.out.println(Combinaison.COULEURS.charAt(5));
        System.out.println(Combinaison.COULEURS.indexOf("B"));
        System.out.println(Combinaison.COULEURS.indexOf("M"));
        System.out.println(Combinaison.COULEURS.indexOf("X"));

        System.out.println("-- J1 : estValide (true, true, false, false, false, false)");
        System.out.println(Combinaison.estValide("r b r v"));
        System.out.println(Combinaison.estValide("RRRR"));
        System.out.println(Combinaison.estValide("RBR"));
        System.out.println(Combinaison.estValide("RBRVX"));
        System.out.println(Combinaison.estValide("R ?RV"));
        System.out.println(Combinaison.estValide(""));

        System.out.println("-- J1 : positions (R B R V)");
        Combinaison c = new Combinaison(Combinaison.normaliser("r b r v"));
        System.out.println(c.couleurA(0) + " " + c.couleurA(1) + " "
                + c.couleurA(2) + " " + c.couleurA(3));

        System.out.println("-- J1 : tirage (true / true)");
        Combinaison t1 = Combinaison.tirer(new Random(12));
        Combinaison t2 = Combinaison.tirer(new Random(12));
        System.out.println(t1.getCode().equals(t2.getCode()));
        System.out.println(Combinaison.estValide(t1.getCode()));

        // ===== J2 (pages 9 à 11) =====
        System.out.println("-- J2 : regression");
        tester("RBRV", "RBRV"); // 4 0
        tester("RBRV", "JJOO"); // 0 0
        tester("RBRV", "RRRR"); // 2 0
        tester("RBRV", "BRRR"); // 1 2
        tester("RBRV", "BRVR"); // 0 4
        tester("RBVJ", "BBOO"); // 1 0
        tester("RRBB", "BBRR"); // 0 4
        tester("RRRR", "RBBB"); // 1 0
        tester("RBVJ", "RBVM"); // 3 0

        System.out.println("-- J2 : un seul bleu (1 0 et 1 0)");
        tester("RBVJ", "BBOO");
        tester("RBVJ", "OBOO");

        System.out.println("-- J2 : enchainer (1 2, 0 0, 1 2)");
        tester("RBRV", "BRRR");
        tester("RBRV", "JJOO");
        tester("RBRV", "BRRR");

        System.out.println("-- J2 : jamais 3 BP + 1 MP (3 0)");
        tester("RBRV", "RBRJ");

        // ===== J3 (page 12) =====
        System.out.println("-- J3 : historique (RRRR 2 0)");
        Combinaison secretJ3 = new Combinaison("RBRV");
        ArrayList<Essai> liste = new ArrayList<>();
        for (String code : new String[]{"JJOO", "RRRR", "BRRR"}) {
            Combinaison prop = new Combinaison(code);
            liste.add(new Essai(prop, Evaluateur.evaluer(secretJ3, prop)));
        }
        afficher(liste.get(1));

        // ===== J4 (page 13) =====
        System.out.println("-- J4 : proteger compteur et secret");
        Partie p = new Partie(new Combinaison("RBRV"));
        System.out.println(p.getSecretRevele());
        System.out.println(p.proposer("XYZ") + " / " + p.getNombreEssais());
        System.out.println(p.proposer("b r r r") + " / " + p.getNombreEssais());
        afficher(p.getEssai(0));

        System.out.println("-- J4 : gagner au dixieme essai");
        Partie g = new Partie(new Combinaison("RBRV"));
        for (int i = 0; i < 9; i++) {
            g.proposer("JJOO");
        }
        g.proposer("RBRV");
        System.out.println(g.getEtat() + " / " + g.getNombreEssais()
                + " / " + g.getSecretRevele());
        System.out.println(g.proposer("JJOO") + " / " + g.getNombreEssais());
        afficher(g.getEssai(9));

        System.out.println("-- J4 : epuiser les essais");
        Partie d = new Partie(new Combinaison("RBRV"));
        for (int i = 0; i < 10; i++) {
            d.proposer("JJOO");
        }
        System.out.println(d.getEtat() + " / " + d.getNombreEssais()
                + " / " + d.getSecretRevele());
        afficher(d.getEssai(0));
        afficher(d.getEssai(9));
    }
}
      
