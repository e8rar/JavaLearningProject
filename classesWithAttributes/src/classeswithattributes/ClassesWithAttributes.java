/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package classeswithattributes;

/**
 *
 * @author ebrar
 */
public class ClassesWithAttributes {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
     product prod=new product();
     prod.name="laptop";
     prod.description="hp laptop";
     prod.price=45204;
     prod.stockAmount=2;
     prod.id=8;
     System.out.println(prod.name);
     System.out.println(prod.description);
     System.out.println(prod.price);
     System.out.println(prod.stockAmount);
     System.out.println(prod.id);
     
     ProductManager prodManager = new ProductManager();
     prodManager.add(prod);
    }
    
}





