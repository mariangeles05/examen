/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package seriefibonacci;

/**
 *
 * @author Sala 101
 */

import java.util.Scanner;

public class SerieFibonacci {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
    Scanner sc = new Scanner(System.in);
    
    
    
            System.out.println ("Ingrese el numero que desee");
            int num =  sc.nextInt();
            
            int a = 0, b = 1; 
            for(int i = 0 ; i <= num ; i++ ){
                System.out.println (a + " ");
                int suma = a + b;
                a = b ;
                b = suma;
            }
                
            
            
            
        
        
        
        
        
        
    }
    
}
