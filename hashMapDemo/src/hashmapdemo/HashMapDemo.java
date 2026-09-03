/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hashmapdemo;
import java.util.HashMap;


/**
 *
 * @author ebrar
 */
public class HashMapDemo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

       HashMap<String,String> sozluk = new HashMap<String,String>();
       
       sozluk.put("book","kitap"); //put eklemek için kullanılır . 
       sozluk.put("table","kitap");
       sozluk.put("key","anahtar");
       
       System.out.println(sozluk.size());
       
       System.out.println(sozluk);
       System.out.println(sozluk.get("table"));
        
        
        
        
        
    }
    
}
