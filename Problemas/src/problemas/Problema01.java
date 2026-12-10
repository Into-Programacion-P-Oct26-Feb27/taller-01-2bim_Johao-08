/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package problemas;

/**
 *
 * @author johao
 */
public class Problema01 {

    public static void main(String[] args) {

        int total1 = 0;
        int total2 = 0;
        int total3 = 0;
        int total4 = 0;
        String informe = "";

        for (int i = 30; i >= 10; i--) {
            int col1 = i;
            int col2 = i * 2;
            int col3 = i * 3;
            int col4 = i * 4;

            total1 = total1 + col1;
            total2 = total2 + col2;
            total3 = total3 + col3;
            total4 = total4 + col4;

            String fila = String.format("%d-%d-%d-%d\n", col1, col2, col3, col4);
            System.out.printf("%s", fila);

        }

        String totales = String.format("Totales = %d-%d-%d-%d", total1, total2, total3, total4);
        System.out.printf("%s", totales);
    }
}
