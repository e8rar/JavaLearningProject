/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exceptionhandling;

/**
 *
 * @author ebrar
 */
public class ExceptionHandling {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        try//içindeki kod bloğunu çalıştırmayı dene anlamındadır 
        {
            int [] sayilar = new int []{1,2,3};
            System.out.println(sayilar[2]);
            
        }catch(Exception exception){//olurda try de hata çıkarsa catch çalıştır .!!! try de oluşan hata catch bloğuna parametre olarak verilir. !!!
           System.out.println("hata olustu!");
            
        } finally{//ister try çalışsın ister catch çalışsın finally bloğu her türlü çalışır.
            System.out.println("ben her turlu calisirim.");
        } 
        
        
        
        
    }
    
}
