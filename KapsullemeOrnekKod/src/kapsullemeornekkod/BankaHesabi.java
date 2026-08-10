/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kapsullemeornekkod;

/**
 *
 * @author ebrar
 */
public class BankaHesabi {
    private String hesapSahibi;
    private String hesapNo;
    private double bakiye;
    
    public BankaHesabi(String hesapSahibi , String hesapNo , double bakiye){
        this.bakiye=bakiye;
        this.hesapNo=hesapNo;
        this.hesapSahibi=hesapSahibi;
        
        if(this.bakiye<0){
            this.bakiye=0;
        }
        
    }
    public String gethesapSahibi(){//getter veriyi okumak için , veriyi dışarıya döndürür bu yüzden return kullanılır 
        return this.hesapSahibi;
    }
    public String gethesapNo(){
        return this.hesapNo;
    }
    public double getbakiye(){
        return this.bakiye;
    }
    public void sethesapSahibi(String hesapSahibi){//setter yazma metodu guncellemek için kullanılır , veriyi değiştirmek istersek kullanırız
        this.hesapSahibi=hesapSahibi;
    }
    public void sethesapNo(String hesapNo){
        this.hesapNo=hesapNo;
    }
    public void setbakiye(double bakiye){
        this.bakiye = bakiye;
        if(this.bakiye<0){
            System.out.println("negatif bakiye olamaz!");
        }
    }
    public void paraYatir(double para){
        if(para>0){
            this.bakiye+=para;
        }else{
            System.out.println("Bu miktar gecersiz!!!");
        }
    }
    public void paraCek(double miktar){
        if(miktar>0){
            if(this.bakiye>=miktar){
              this.bakiye-=miktar;
            }else{
                System.out.println("bakiye yetersiz!");
                
            }
        }else{
            System.out.println("Gecerli bir miktar degil!");
        }
    }
    public void hesapBilgisiYazdir(){
        System.out.println("hesap sahibi : " +this.hesapSahibi);
        System.out.println("hesap numarası: " +this.hesapNo);
        System.out.println("bakiye : " +this.bakiye);
        
    }
    
}
