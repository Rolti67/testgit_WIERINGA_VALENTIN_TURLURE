/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

import java.util.ArrayList;

/**
 *
 * @author renau
 */
public class Partie {
    public static final int MAX_ESSAIS = 10;
    private final Combinaison secret;
    private final ArrayList<Essai> essais = new ArrayList<>();
    private String etat = "en cours";

    public Partie(Combinaison secret) { this.secret = secret; }

    public boolean proposer(String saisie) {
        if (estTerminee() || !Combinaison.estValide(saisie)) return false;
        Combinaison prop = new Combinaison(Combinaison.normaliser(saisie));
        Resultats r = Evaluateur.evaluer(secret, prop);
        essais.add(new Essai(prop, r));
        if (r.getBienPlaces() == 4) etat = "gagnee";
        else if (essais.size() == MAX_ESSAIS) etat = "perdue";
        return true;
    }

    public int getNombreEssais() { return essais.size(); }
    public Essai getEssai(int i) { return essais.get(i); }
    public String getEtat() { return etat; }
    public boolean estTerminee() { return !etat.equals("en cours"); }
    public String getSecretRevele() {
        return estTerminee() ? secret.getCode() : "? ? ? ?";
    }
    
}
