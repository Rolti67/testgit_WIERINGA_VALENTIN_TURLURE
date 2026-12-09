/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

/**
 *
 * @author renau
 */
public class Resultats {
     private final int bienPlaces, malPlaces;

    public Resultats(int bienPlaces, int malPlaces) {
        this.bienPlaces = bienPlaces;
        this.malPlaces = malPlaces;
    }

    public int getBienPlaces() { return bienPlaces; }
    public int getMalPlaces() { return malPlaces; }
    
}
