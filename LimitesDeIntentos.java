/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package limites.de.intentos;

/**
 *
 * @author Sala 101
 */

import java.util.Scanner;
public class LimitesDeIntentos {
    

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       
        Scanner sc = new Scanner(System.in);
        
        System.out.println ("Bienvenido docente");
        System.out.println ("Inicia sesion para ingresar");
        
        
        
        //System.out.println ("Bienvenido profesor");

        String User = "profesor";
        String Pass = "2025";


        Boolean Acceso = false;
        
      
        
        for(int i = 1; i <= 3; i++){
           
           System.out.println("Ingresa tu usuario");
           String UserLog = sc.nextLine();

           System.out.println("Ingresa tu Contraseña");
           String PassLong = sc.nextLine();
           
              
                   
           
           if (UserLog.equals(User) && PassLong.equals(Pass)) {
               System.out.println ("Bienvenmido profesor a el sistema");
               Acceso = true;
               break;
                     
           }
           else {
              System.out.println("Datos incorrectos"); 
              System.out.println("Vuelve a intentarlo");
           }
        }
        if (!Acceso){
            System.out.println("Has intentado muchas veces, intantalo mas tarde");
            sc.close();
        }
        
        
        
        
    }
    
}
