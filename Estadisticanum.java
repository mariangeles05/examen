/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package estadisticanum;

/**
 *
 * @author Sala 101
 */

import java.util.Scanner;

public class Estadisticanum {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int[] num = new int[5];
        int sum = 0 ;
        
        for(int i = 0 ; i < 5 ; i++ ){

            System.out.println ("Ingrese el numero que desee" + (i+1) + ": ");
            num [i] = sc.nextInt();
            sum += num[i];
         
         }
        
        int mayor = num[0], menor = num[0];
        for ( int n : num) {
        if( n > mayor ) mayor = n;
        if( n < menor ) menor = n;

         }
        double promedio = (double) sum/5;
        

         System.out.println ("Mayor: " + mayor );
         System.out.println ("Menor:  " + menor );
         System.out.println ("Promedio: " + promedio);

       
        
    }
    
}
