/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package quizornek;

/**
 *
 * @author ebrar
 */
public class QuizOrnek {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        Kitap kitap1 = new Kitap("NUTUK" , "MUSTAFA KEMAL ATATURK",457,10.0 );
        Kitap kitap2 = new Kitap("SUC VE CEZA" ,"DOSTOVYESKİ"  , 250,520);
        
        kitap1.BilgiYazdir();
        kitap2.BilgiYazdir();
        
        kitap1.fiyatGuncelle(56);
        
              
        
        
    }
    
}
