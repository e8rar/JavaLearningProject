/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package elektrikliaractakipsistemi;

/**
 *
 * @author ebrar
 */
public class ElektrikliAracTakipSistemi {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        ElektrikliAraba araba1 = new ElektrikliAraba ("Tesla");
        ElektrikliAraba araba2 = new ElektrikliAraba ("Togg");
        
        araba1.durumYazdir();
       
        
        araba1.sur(40);
       
        araba1.durumYazdir();
        araba1.sur(80);
        araba1.durumYazdir();
        araba1.sarjEt();
        araba1.durumYazdir();
    }
    
}
