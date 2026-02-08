/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package puissance4;

/**
 *
 * @author Admin
 */
public class Plateau {
    public int[][] plateau;
    public String joueur1;
    public String joueur2;
    public Plateau(){
        this.plateau=new int[8][8];
        for(int i=plateau.length-1; i>=0; i--){
            for(int j=plateau[0].length-1; j>=0; j--){
            plateau[i][j]=0;}
                }}
    public Plateau(int i, int j){
        this.plateau=new int[i][j];}
    
    public void placerPion(int j, String joueur){
        for(int i=plateau.length-1; i>0; i--){
            if(plateau[i][j-1]==0){
                switch(joueur){
                case"joueur1": plateau[i][j-1]=1;break;
                case"joueur2": plateau[i][j-1]=2;break;
                }
            return;}}}
            
    public void afficherPlateau(){
        for(int i=0; i<plateau.length;i++){
            for(int j=0; j<plateau[i].length;j++){
                System.out.print(plateau[i][j]+" ");}
            System.out.println();}}
    public boolean verifVictoire(){
        for(int i=0; i<plateau.length;i++){
            for(int j=0; j<plateau[i].length-3;j++){
                if(plateau[i][j]!=0 && plateau[i][j]==plateau[i][j+1] && plateau[i][j]==plateau[i][j+2] && plateau[i][j]==plateau[i][j+3] ){
                    return true;}
                }
            }
        for(int j=0; j<plateau[0].length;j++){
            for(int i=0; i<plateau.length-3;i++){
                if(plateau[i][j]!=0 && plateau[i][j]==plateau[i+1][j] && plateau[i][j]==plateau[i+2][j] && plateau[i][j]==plateau[i+3][j] ){
                    return true;}}}
        for(int i=0; i<plateau.length-3;i++){
            for(int j=0; j<plateau[i].length-3;j++){
                if(plateau[i][j]!=0 && plateau[i][j]==plateau[i+1][j+1] && plateau[i][j]==plateau[i+2][j+2] && plateau[i][j]==plateau[i+3][j+3] ){
                    return true;}}}
        for(int i=0; i<plateau.length-3;i++){
            for(int j=3; j<plateau[i].length;j++){
                if(plateau[i][j]!=0 && plateau[i][j]==plateau[i+1][j-1] && plateau[i][j]==plateau[i+2][j-2] && plateau[i][j]==plateau[i+3][j-3] ){
                    return true;}}}
        for(int i=3; i<plateau.length;i++){
            for(int j=3; j<plateau[i].length;j++){
                if(plateau[i][j]!=0 && plateau[i][j]==plateau[i-1][j-1] && plateau[i][j]==plateau[i-2][j-2] && plateau[i][j]==plateau[i-3][j-3] ){
                    return true;}}}
        for(int i=3; i<plateau.length;i++){
            for(int j=0; j<plateau[i].length-3;j++){
                if(plateau[i][j]!=0 && plateau[i][j]==plateau[i-1][j+1] && plateau[i][j]==plateau[i-2][j+2] && plateau[i][j]==plateau[i-3][j+3] ){
                    return true;}}}
        
    return false;}


}
