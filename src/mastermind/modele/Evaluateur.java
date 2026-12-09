/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

/**
 *
 * @author renau
 */
public class Evaluateur {
     public static Resultats evaluer(Combinaison secret, Combinaison proposition) {
        int bp = 0, mp = 0;
        int[] resteS = new int[6], resteP = new int[6];

        for (int i = 0; i < 4; i++) {
            String s = secret.couleurA(i), p = proposition.couleurA(i);
            if (s.equals(p)) {
                bp++;
            } else {
                resteS[Combinaison.COULEURS.indexOf(s)]++;
                resteP[Combinaison.COULEURS.indexOf(p)]++;
            }
        }
        for (int c = 0; c < 6; c++) {
            mp += Math.min(resteS[c], resteP[c]);
        }
        return new Resultats(bp, mp);
    }
    
}
