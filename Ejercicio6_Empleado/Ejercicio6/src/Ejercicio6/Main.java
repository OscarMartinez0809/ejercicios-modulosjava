package Ejercicio6;

import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Clave del empleado: ");
        String clave = sc.nextLine();

        System.out.print("Salario mensual: ");
        double salario = sc.nextDouble();

        System.out.print("Porcentaje de impuestos: ");
        double impuestos = sc.nextDouble();

        Empleado empleado = new Empleado(clave, salario, impuestos);

        System.out.println("\nSalario neto: $" + empleado.calcularSalarioNeto());

        System.out.print("\n¿Desea aplicar un aumento? (si/no): ");
        sc.nextLine(); // limpiar buffer
        String respuesta = sc.nextLine().toLowerCase();

        if (respuesta.equals("si"))
        {
            System.out.print("Ingrese porcentaje de aumento: ");
            double aumento = sc.nextDouble();
            empleado.aplicarAumento(aumento);

            System.out.println("Nuevo salario mensual: $" + empleado.getSalarioMensual());
            System.out.println("Nuevo salario neto: $" + empleado.calcularSalarioNeto());
        }

        System.out.println("\nResumen del empleado:");
        System.out.println("Clave: " + empleado.getClave());
        System.out.println("Salario mensual: $" + empleado.getSalarioMensual());
        System.out.println("Porcentaje de impuestos: " + empleado.getPorcentajeImpuestos() + "%");
        System.out.println("Salario neto final: $" + empleado.calcularSalarioNeto());
    }
}

