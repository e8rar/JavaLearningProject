/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arrays;

/**
 *
 * @author ebrar
 */
public class Arrays {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String[] ogrenciler = new String[4];
        ogrenciler[0]="alp";
        ogrenciler[1]="derin";
        ogrenciler[2]="bilge";
        ogrenciler[3]="ebrar";
                
         for(int i=0; i<ogrenciler.length;i++){//leght : dizi sayısı kadar anlamında
             System.out.println(ogrenciler[i]);
         }       
        
    }
    
}
