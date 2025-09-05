/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package factorial;

/**
 *
 * @author Sala 101
 */

import java.util.Scanner;

public class Factorial {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
            Scanner sc = new Scanner(System.in);
            
            int num ;
            
            System.out.println ("Ingrese el numero que desee: ");
            
            num = sc.nextInt();
            
            long facto = 1;
            
             for(int i = 1 ; i <= num ; i++ ){
                 facto *= i;
             }
             
            System.out.println ("Su numero es " + num + " y el factotial de su numero es " + facto +" " );

             
    }
    
}
