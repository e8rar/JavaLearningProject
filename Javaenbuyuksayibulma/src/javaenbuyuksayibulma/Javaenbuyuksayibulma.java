/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaenbuyuksayibulma;

/**
 *
 * @author ebrar
 */
public class Javaenbuyuksayibulma {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int sayi1=10;
        int sayi2=35;
        int sayi3=67;
        
        int enBuyuksayi;
        
        if(sayi1<sayi2 && sayi3<sayi2){
            enBuyuksayi=sayi2;
        }else if(sayi2<sayi3 && sayi1<sayi3){
            enBuyuksayi=sayi3;
        }else{
            enBuyuksayi=sayi1;
        }
        
        
          System.out.println("en buyuk sayi:"+enBuyuksayi);
    }
    
  
}
