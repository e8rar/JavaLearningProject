/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package polymorphisim;

/**
 *
 * @author ebrar
 */
public class Polymorphisim {//çok biçimlilik demektir 

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
          BaseLogger[] loggers = new BaseLogger[]{new FileLogger(),new EmailLogger(),new DataBaseLogger()};
          for (BaseLogger logger:loggers ){
              logger.Log("log mesaji");
          }
          
    }
    
}
