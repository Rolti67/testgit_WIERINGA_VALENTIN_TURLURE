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
public class Combinaison {
    public static final String COULEURS = "RBVJOM";
    private final String code;

    public Combinaison(String code) { this.code = code; }

    public String getCode() { return code; }

    public String couleurA(int position) {
        return String.valueOf(code.charAt(position));
    }
    public static String normaliser(String saisie) {
        return saisie == null ? "" : saisie.replace(" ", "").toUpperCase();
    }
    public static boolean estValide(String saisie) {
        String s = normaliser(saisie);
        if (s.length() != 4) return false;
        for (char c : s.toCharArray()) {
            if (COULEURS.indexOf(c) == -1) return false;
        }
        return true;
    }

    public static Combinaison tirer(Random hasard) {
        String s = "";
        for (int i = 0; i < 4; i++) {
            s += COULEURS.charAt(hasard.nextInt(COULEURS.length()));
        }
        return new Combinaison(s);
    }
}