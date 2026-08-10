/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizornek;

/**
 *
 * @author ebrar
 */
public class Kitap {
    
    public String ad;
    public String yazar;
    public int sayfaSayisi ;
    public double fiyat;
    
    public Kitap(String ad , String yazar , int sayfaSayisi , double fiyat){
        this.ad=ad;
        this.fiyat=fiyat;
        this.sayfaSayisi=sayfaSayisi;
        this.yazar=yazar;
     
    }
    
    public void BilgiYazdir(){
      System.out.println("kitap adi:" +this.ad); 
      System.out.println("kitap fiyati : " +fiyat);
      System.out.println("kitap sayfa sayisi: " +sayfaSayisi);
      System.out.println("kitabin yazari: " +yazar);
      
    }
    
   public void fiyatGuncelle(int yenifiyat){
      this.fiyat=yenifiyat;
      System.out.println(+yenifiyat);
   }
}
