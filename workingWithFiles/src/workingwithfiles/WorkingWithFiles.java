/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package workingwithfiles;

/**
 *
 * @author ebrar
 */
import java.io.File;
import java.io.IOException;

public class WorkingWithFiles {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
       File file = new File ("C:\\javademo\\files\\students.txt");
       
       try{
           if(file.createNewFile()){//if içinde dosya oluşturacak fonksiyon
               System.out.println("dosya olusturuldu.");
           }else{
               System.out.println("dosya zaten mevcut");
           }
       }catch (IOException e){
           e.printStackTrace();
       }
       
       
       
        
    }
    
}
