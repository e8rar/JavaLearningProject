/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package quizornekkombi;

/**
 *
 * @author ebrar
 */
public class QuizOrnekKombi {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Kombi kombi1 = new Kombi ("bosh");
        Kombi kombi2= new Kombi ("Demirdokum");
        
        kombi1.DurumYazdir();
        kombi2.DurumYazdir();
        
        kombi1.ac();
        kombi1.sicaklikAyarla(24);
        kombi2.kapat();
        
        kombi1.DurumYazdir();
        kombi2.DurumYazdir();
        
    }
    
}
