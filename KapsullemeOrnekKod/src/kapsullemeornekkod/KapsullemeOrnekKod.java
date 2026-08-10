/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package kapsullemeornekkod;

/**
 *
 * @author ebrar
 */
public class KapsullemeOrnekKod {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       BankaHesabi hesap1 = new BankaHesabi("ebrar","4562892",23000.0);
       
        
       
       hesap1.hesapBilgisiYazdir();
       
       hesap1.paraCek(45000.0);
       hesap1.hesapBilgisiYazdir();
       hesap1.paraYatir(32000.0);
       hesap1.hesapBilgisiYazdir();
       
    }
    
}
