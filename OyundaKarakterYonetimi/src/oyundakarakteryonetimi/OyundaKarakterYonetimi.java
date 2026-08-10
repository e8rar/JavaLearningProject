/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package oyundakarakteryonetimi;

/**
 *
 * @author ebrar
 */
public class OyundaKarakterYonetimi {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      OyunKarakteri karakter1 = new OyunKarakteri("savasci");
      OyunKarakteri karakter2 = new OyunKarakteri("buyucu");
      
      karakter1.durumYazdir();
      karakter2.durumYazdir();
      
      karakter1.HasarAl(30);
      karakter2.seviyeAtla();
      
      karakter1.durumYazdir();
      karakter2.durumYazdir();
        
    }
    
}
