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
    public static Resultat evaluer(Combinaison secret, Combinaison proposition) {
        int bienPlaces = 0;
        int malPlaces = 0;
        int[] resteSecret = new int[6];
        int[] resteProposition = new int[6];

       
        for (int i = 0; i < 4; i++) {
            String lettreSecret = secret.couleurA(i);
            String lettreProposition = proposition.couleurA(i);
            if (lettreSecret.equals(lettreProposition)) {
                bienPlaces++;
            } else {
                resteSecret[Combinaison.COULEURS.indexOf(lettreSecret)]++;
                resteProposition[Combinaison.COULEURS.indexOf(lettreProposition)]++;
            }
        }

        for (int couleur = 0; couleur < 6; couleur++) {
            malPlaces += Math.min(resteSecret[couleur], resteProposition[couleur]);
        }

        return new Resultat(bienPlaces, malPlaces);
    }
    
}
