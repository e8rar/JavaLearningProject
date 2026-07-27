/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cokboyutludizi;

/**
 *
 * @author ebrar
 */
public class Cokboyutludizi {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     
    String [][] sehirler = new String[3][3];    
        
    sehirler[0][0]="istanbul";
    sehirler[0][1]="bursa";
    sehirler[0][2]="bilecik";
    sehirler[1][0]="ankara";
    sehirler[1][1]="konya";
    sehirler[1][2]="kayseri";
    sehirler[2][0]="diyarbakır";
    sehirler[2][1]="mardin";
    sehirler[2][2]="gaziantep";
  
        for(int i=0;i<3;i++){
            System.out.println("-------");
            for(int j=0;j<3;j++){
                System.out.println(sehirler[i][j]);
            }
        }
    }
    
}
