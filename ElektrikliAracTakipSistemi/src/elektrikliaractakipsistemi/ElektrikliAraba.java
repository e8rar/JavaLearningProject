/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package elektrikliaractakipsistemi;

/**
 *
 * @author ebrar
 */
public class ElektrikliAraba {
    
    private String model;
    private int batarya;
    private int toplamMesafe;
    
    public  ElektrikliAraba(String model){
        this.batarya = 100;
        this.toplamMesafe=0;
        this.model=model;
        
    }
    public String getmodel(){
        return model;
    }
    public int getbatarya(){
        return batarya;
    }
    public int gettoplamMesafe(){
        return toplamMesafe;
    }
    public void setmodel(String model){
        this.model=model;
    }
    public void setbatarya(int batarya){
        this.batarya=batarya;
        if(this.batarya>0 || this.batarya>100){
            this.batarya=0;
        }
    }
    public void settoplamMesafe(){
        this.toplamMesafe=toplamMesafe;
    }
    
    public void sur(int km){
        if(this.batarya>= km){
            this.batarya-=km;
            this.toplamMesafe += km;
        
        }else{
            System.out.println("Batarya yetersiz ! Sarj et !");
        }
        
    }
    public void sarjEt(){
        this.batarya=100; 
    }
    
    public void durumYazdir(){
        System.out.println("model :" +this.model);
        System.out.println("batarya:" +this.batarya);
        System.out.println("toplamMesafe :"+this.toplamMesafe);
    }
}
