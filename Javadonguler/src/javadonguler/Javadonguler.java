/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javadonguler;

/**
 *
 * @author ebrar
 */
public class Javadonguler {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        for (int i=2 ; i<20 ;i++){
            System.out.println(i);
        }
        System.out.println(" for dongusu bitti ");
        
        
        int i=1;
        
        while (i<10){
            System.out.println(i);
            i++;
        }
        System.out.println("while dongusu bitti.");
        
        
        //do donguye şart kontrol etmeksizin başlar 
        int j=1;
        do{     
            System.out.println(j);//kod do nun içinde tanımlı
        j+=2;
        }while(j<10);
        
        System.out.println("do-while dongusu bitti.");
    }
    
    
}
