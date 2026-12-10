/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package problemas;

/**
 *
 * @author johao
 */
public class Problema02 {
    
    
      public static void main(String[] args) {
        double fahrenheit = 20.0;
        double celsius;
        String reporte = ""; 

       
        for (int i = 0; i <= 20; i++) {
            celsius = (5.0 / 9.0) * (fahrenheit - 32);

           
            reporte = String.format(
                    "%sOperación(%d) Fahrenheit: %.2f ===> Celcius: %.2f\n",
                    reporte, i, fahrenheit, celsius);

            fahrenheit += 4; 
        }

        
        System.out.printf("%s",reporte);
    }
}
