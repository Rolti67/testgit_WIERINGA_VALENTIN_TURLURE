/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

/**
 *
 * @author renau
 */
public class Essai {
    private final Combinaison proposition;
    private final Resultats resultat;

    public Essai(Combinaison proposition, Resultats resultat) {
        this.proposition = proposition;
        this.resultat = resultat;
    }

    public Combinaison getProposition() { return proposition; }
    public Resultats getResultat() { return resultat; }
}
