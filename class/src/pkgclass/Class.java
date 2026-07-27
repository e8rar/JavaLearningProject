/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkgclass;

/**
 *
 * @author ebrar
 */
public class Class {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
       CustomerManager manager = new CustomerManager(); //bellekte castomermanager türünde bir nesne ürettik 
       //classlar referans tiptir (int,string ,byte olmasının hiçbir önemi yoktur.)
       
       manager.add();
       manager.remove();
       manager.update();
       
       int sayi1=10;
       int sayi2=20;
       sayi2 = sayi1;
       sayi1 = 30;
       System.out.println(sayi2);
       
       int[] sayilar1 = new int [] {1,2,3};
       int[] sayilar2 = new int [] {4,5,6};
       
       sayilar2=sayilar1;
       sayilar1[0]=10;
       System.out.println(sayilar2[0]);
       
       
       
    }
    
}
