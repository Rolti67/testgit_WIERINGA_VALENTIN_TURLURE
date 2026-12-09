/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.console;
import java.util.Random;
import mastermind.modele.Combinaison;
import mastermind.modele.Essai;
import mastermind.modele.Partie;
/**
 *
 * @author roela
 */
public class MainConsole {
    static void afficherLigne(int numero,Essai essai){
    String proposition = "....";
    String bp = "-";
    String mp = "-";
    if (essai != null){
       proposition = "";
            for (int i = 0; i < 4; i++) {
                proposition += essai.getProposition().couleurA(i) + " ";
            }
            
        }
    }
    }
