/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizornekkombi;

/**
 *
 * @author ebrar
 */
public class Kombi {
    public String marka;
    public int HedefSicaklik;
    public boolean calisiyorMu;
    
    public Kombi (String marka){
        this.HedefSicaklik = 20;
        this.calisiyorMu=false;
        this.marka=marka;
        
    }
    
    public void ac (){
        this.calisiyorMu=true;
    }
    public void kapat (){
        this.calisiyorMu=false;
    }
    
    public void sicaklikAyarla(int yeniSicaklik){
        this.HedefSicaklik=yeniSicaklik;
    }
    
    public void DurumYazdir(){
        System.out.println("cihaz markasi : " +marka);
        System.out.println("cihazin calisma durumu : " + calisiyorMu);
        System.out.println("cihaz sicakliği : "+this.HedefSicaklik);
    }
    
    
}
