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

        int contConsultas = 0;
        int contDepositos = 0;
        int contRetiros = 0;

        double totalDepositado = 0;
        double totalRetirado = 0;

        String infoCliente = "";
        String informeConsulta = "Número de consultas de saldo: 0\n";
        String informeDepositos = "Número de depósitos: 0\n";
        String informeRetiros = "Número de retiros: 0\n";
        String informeTotalDepositado = "Total depositado: $0.00\n";
        String informeTotalRetirado = "Total retirado: $0.00\n";
        String informeSaldoFinal = "";
        String reporte = "";

        System.out.print("Ingrese el nombre del cliente: ");
        nombreCliente = entrada.nextLine();

        System.out.print("Ingrese el saldo inicial de la cuenta: ");
        saldoInicial = entrada.nextDouble();
        saldoActual = saldoInicial;

        infoCliente = String.format("\nREPORTE DE OPERACIONES BANCARIAS\n\n"
                + "Cliente: %s\n"
                + "Saldo inicial: $%.2f\n\n"
                + "Resumen de operaciones:\n\n",
                nombreCliente, saldoInicial);

        informeSaldoFinal = String.format("Saldo final: $%.2f\n", saldoActual);

        do {
            
            System.out.printf("\nOPERACIONES BANCARIAS\n\n"
                    + "1. Consultar saldo\n"
                    + "2. Depositar dinero\n"
                    + "3. Retirar dinero\n"
                    + "4. Finalizar operaciones\n\n"
                    + "Seleccione una opción: ");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    contConsultas = contConsultas + 1;
                    
                    System.out.printf("Saldo disponible: $%.2f\n", saldoActual);
                    
                    informeConsulta = String.format(
                            "Número de consultas de saldo: %d\n", contConsultas);
                    break;

                case 2:
                    System.out.print("Ingrese la cantidad de dinero a depositar: ");
                    monto = entrada.nextDouble();

                    if (monto > 0) {
                        
                        saldoActual = saldoActual + monto;
                        contDepositos = contDepositos + 1;
                        totalDepositado = totalDepositado + monto;
                        
                        System.out.printf("Depósito realizado con éxito\n"
                                + "Saldo actual: $%.2f\n", saldoActual);
                        
                        
                        informeDepositos = String.format(
                                "Número de depósitos: %d\n", contDepositos);
                        
                        informeTotalDepositado = String.format(
                                "Total depositado: $%.2f\n", totalDepositado);
                        
                        informeSaldoFinal = String.format(
                                "Saldo final: $%.2f\n", saldoActual);
                        
                    } else {
                        System.out.println("La cantidad a depositar debe "
                                + "ser mayor a cero");
                    }
                    break;

                case 3:
                    System.out.print("Ingrese la cantidad de dinero a retirar: ");
                    monto = entrada.nextDouble();

                    if (monto <= 0) {
                        
                        System.out.println("La cantidad a retirar debe "
                                + "ser mayor a cero");
                        
                    } else if (monto > saldoActual) {
                        
                        System.out.printf("Saldo insuficiente\n"
                                + "Saldo disponible: $%.2f\n", saldoActual);
                        
                    } else {
                        
                        saldoActual = saldoActual - monto;
                        contRetiros = contRetiros + 1;
                        totalRetirado = totalRetirado + monto;
                        
                        System.out.printf("Retiro realizado con éxito\n"
                                + "Saldo actual: $%.2f\n", saldoActual);
                        
                        informeRetiros = String.format(
                                "Número de retiros: %d\n", contRetiros);
                        
                        informeTotalRetirado = String.format(
                                "Total retirado: $%.2f\n", totalRetirado);
                        
                        informeSaldoFinal = String.format(
                                "Saldo final: $%.2f\n", saldoActual);
                        
                    }
                    break;

                case 4:
                    break;

                default:
                    
                    System.out.println("Ingrese un valor entre 1 y 4");
                    break;
            }
        } while (opcion != 4);

        reporte = String.format("%s%s%s%s%s%s%s",
                infoCliente,
                informeConsulta,
                informeDepositos,
                informeRetiros,
                informeTotalDepositado,
                informeTotalRetirado,
                informeSaldoFinal);

        System.out.printf("%s", reporte);
    }
}
