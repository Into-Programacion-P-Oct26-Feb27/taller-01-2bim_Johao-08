/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package problemas;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author johao
 */
public class Problema04 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        String nombreCliente;
        double saldoInicial;
        double saldoActual;
        double monto;
        int opcion;
        int contDepositos = 0;
        int contRetiros = 0;
        double totalDepositado = 0;
        double totalRetirado = 0;
        String historialOperaciones = "";

        System.out.println("Ingrese el nombre del cliente: ");
        nombreCliente = entrada.nextLine();

        System.out.println("Ingrese el saldo inicial de la cuenta: ");
        saldoInicial = entrada.nextDouble();
        saldoActual = saldoInicial;

        do {
            System.out.printf("\nOPERACIONES BANCARIAS\n"
                    + "1. Consultar saldo\n"
                    + "2. Depositar dinero\n"
                    + "3. Retirar dinero\n"
                    + "4. Finalizar operaciones\n"
                    + "Seleccione una opción: ");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    System.out.printf("Saldo disponible: $%.2f%n", saldoActual);
                    break;

                case 2:
                    System.out.print("Ingrese la cantidad de dinero a depositar: ");
                    monto = entrada.nextDouble();


    }
}
