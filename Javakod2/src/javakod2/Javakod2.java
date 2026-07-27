/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javakod2;

/**
 *
 * @author ebrar
 */
public class Javakod2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //case senstivite / java dili büyük-küçük harflere duyarlı bir dildir
        
        int sayi=10; //tam sayı olduğu için int ile tanımladık
        
        String mesaj = "kalem sayisi :";
        
        System.out.println("kalem sayim : "+  sayi);  //yukarıda tanımlanan sayıyı ekledik . Eklerken + kullanarak ekledik . + ile değişkennin arasında boşluk olması sorun değil 
        System.out.println("kalem sayim : " +sayi); 
      
        System.out.println(mesaj+sayi);//metin ve sayıyı değişken olarak tanımladıktan sonra da ikisini birlikte çağırabiliriz.
        
        
    }
    
}
