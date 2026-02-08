/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package puissance4;

import java.util.Scanner;
public class Puissance4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Plateau monPlateau = new Plateau(6,7);
        Scanner sc = new Scanner(System.in);
        boolean gagne=false;
        int tour=1;
        String joueur="";
        while(!gagne){
            if(tour%2==0){
                joueur="joueur2";
            }
            else{
                joueur="joueur1";
            }
            System.out.println("C'est le tour au "+ joueur+ " Choisissez une colonne");
            int choix = sc.nextInt();
            if (choix<0 || choix>6){
                System.out.println("colonne invalide rejoue");
                choix=sc.nextInt();}
            monPlateau.placerPion(choix, joueur);
            monPlateau.afficherPlateau();
            if(monPlateau.verifVictoire()){
                System.out.println("Felicitation au " + joueur +" pour la victoire");
                gagne=true;
             }
            else if(tour==42){
                System.out.println("Match nul, le plateau est plein");
                gagne=true;
            }
        tour++;
        
        
        
        
        
        
        
        
        
        
        
        
        }
        
    }
    
}
