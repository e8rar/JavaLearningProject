/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package overriding;

/**
 *
 * @author ebrar
 */
public class Overriding {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      BaseKrediManager [] krediManagers = new BaseKrediManager[]
      {new OgretmenKrediManager (), new TarimKrediManager(), new OgrenciKrediManager()} ;
        
      for (BaseKrediManager krediManager : krediManagers) {
         System.out.println(krediManager.Hesapla(1000));
      }
    }
    
}
