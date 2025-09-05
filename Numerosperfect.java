/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package numerosperfect;

/**
 *
 * @author Sala 101
 */

import java.util.Scanner;
public class Numerosperfect {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    Scanner sc = new Scanner(System.in);
    
    System.out.println ("Ingrese el numero que desee");
    int num =  sc.nextInt();
    
    int sum = 0 ;
    for (int i = 1 ; i < num ; i++){
        
            if (num % i == 0 ){
              sum  += i;
            }
        
         }
          if (sum == num){
          System.out.println ( num + "  es un numero perfecto"); 
                
            }  
            else{
            
            System.out.println ( num + "  no es un numero perfecto");
       } 
    
    
}
