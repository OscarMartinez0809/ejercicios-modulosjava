package Ejercicio4;

import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        // Datos iniciales
        System.out.print("Número de cuenta: ");
        String numero = sc.nextLine();

        System.out.print("Nombre del titular: ");
        String titular = sc.nextLine();

        System.out.print("Saldo inicial: ");
        double saldoInicial = sc.nextDouble();

        Cuenta cuenta = new Cuenta(numero, titular, saldoInicial);

        // Primer depósito
        System.out.print("\nIngrese cantidad a depositar: ");
        double deposito1 = sc.nextDouble();
        cuenta.depositar(deposito1);

        // Menú de siguiente acción
        System.out.print("\n¿Desea hacer otro depósito (D) o un retiro (R)? ");
        sc.nextLine();
        String opcion = sc.nextLine().toUpperCase();

        if (opcion.equals("D"))
        {
            System.out.print("Ingrese cantidad a depositar: ");
            double deposito2 = sc.nextDouble();
            cuenta.depositar(deposito2);
        } else if (opcion.equals("R"))
        {
            System.out.print("Ingrese cantidad a retirar: ");
            double retiro = sc.nextDouble();
            cuenta.retirar(retiro);
        } else
        {
            System.out.println(" Opción no válida. Operación finalizada.");
        }

        // Resumen final
        System.out.println("\n Resumen de cuenta:");
        System.out.println("Titular: " + cuenta.getTitular());
        System.out.println("Número de cuenta: " + cuenta.getNumeroCuenta());
        System.out.println("Saldo final: $" + cuenta.getSaldo());
    }
}

