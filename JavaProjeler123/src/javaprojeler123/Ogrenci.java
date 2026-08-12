/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaprojeler123;

/**
 *
 * @author ebrar
 */
public class Ogrenci {
    
    private String adSoyad;
    private int OgrenciNo;
    private double vize ;
    private double finall;
   
    
    
    public Ogrenci(String adSoyad , int OgrenciNo , double vize , double finall){
        this.adSoyad=adSoyad;
        this.OgrenciNo=OgrenciNo;
        this.vize=vize;
        this.finall=finall;  
    }
    public String getadSoyad(){
        return this.adSoyad;
    } 
    public int getOgrenciNo(){
        return this.OgrenciNo;
    }
    public double getvize(){
        return this.vize;
    }
    public double getfinall(){
        return this.finall;
    }
    public void setadSoyad(String adSoyad){
        this.adSoyad=adSoyad;
    }
    public void setOgrenciNo(int OgrenciNo){
        this.OgrenciNo=OgrenciNo;
    }
    public void setvize(double vize){
        this.vize=vize;
        
        if (this.vize <0 || this.vize>100){
            System.out.println("not 0-100 arasinda olmalidir!!");
        }
    }
    public void setfinall(double finall){
        this.finall=finall;
        
        if(this.finall<0 || this.finall>100){
        System.out.println("not 0-100 arasinda olmalidir!!");
    }
    }
    
    public double OrtalamaHesapla(){
    
      double ortalama = (vize*0.4)+(finall*0.6); 
      
      return ortalama;
    }
    
    
    public boolean gectiMi(){
        
        double ortalama = OrtalamaHesapla();
        
        if(ortalama>50){
           System.out.println("gecti");
            return true;
        }else {
            System.out.println("kaldi");
            return false;
        }
    }
    
    public void durumYazdir(){
       
        System.out.println("ogrenci adi: " +this.adSoyad);
        System.out.println("ogrenci numarasi: "+this.OgrenciNo);
        System.out.println("ogrenci vize notu: "+this.vize);
        System.out.println("ogrenci final notu: "+this.finall);
        System.out.println("ogrenci ortalamasi: " +OrtalamaHesapla());
        System.out.println("ogrenci gecme durumu : " +gectiMi());
        
    }
    
}
