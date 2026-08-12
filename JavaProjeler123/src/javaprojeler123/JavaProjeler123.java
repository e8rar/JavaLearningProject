/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaprojeler123;

/**
 *
 * @author ebrar
 */
public class JavaProjeler123 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        Ogrenci ogrenci1 = new Ogrenci("Gokce Umay" , 2356, 56.5 , 67.9);
        Ogrenci ogrenci2 = new Ogrenci("Alp Timur" , 365, 26.0 , 50.0);
        
        ogrenci1.durumYazdir();
        ogrenci2.durumYazdir();
        
        
    }
    
}
