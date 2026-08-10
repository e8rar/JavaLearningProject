/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oyundakarakteryonetimi;

/**
 *
 * @author ebrar
 */
public class OyunKarakteri {
    
    public String isim;
    public int can ;
    public int seviye;
    
    
    public OyunKarakteri(String isim){
        this.can=100;
        this.seviye=1;
        this.isim=isim;   
    }
    public void HasarAl(int hasar){
        this.can-=hasar;
        if(this.can<0){
            this.can=0;
        }
    }
    public void seviyeAtla(){
        this.seviye++;
    }
    public void durumYazdir(){
        System.out.println("oyuncu ismi: "+isim);
        System.out.println("mevcut can : "+this.can);
        System.out.println("mevcut seviye:"+this.seviye);
    }
}
