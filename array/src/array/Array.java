/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package array;

/**
 *
 * @author ebrar
 */
public class Array {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      
        double[] myList = {1.2 , 1.3 , 4.3 , 5.6};
        double total=0;
        double max = myList[0];
        for(double number:myList){//mylist içindeki numberları gez
            if(max<number){
            max=number;
        }
            total=total+number;
            System.out.println(number);
        }
        System.out.println("Toplam = " + total);
        System.out.println("En buyuk = " + max);
    }
    
}
