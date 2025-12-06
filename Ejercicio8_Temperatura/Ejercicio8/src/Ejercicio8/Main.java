package Ejercicio8;

import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Valor de la temperatura: ");
        double valor = sc.nextDouble();
        sc.nextLine();

        System.out.print("Unidad (Celsius o Fahrenheit): ");
        String unidad = sc.nextLine();

        System.out.print("Fecha de registro (ej. 2025-12-05): ");
        String fecha = sc.nextLine();

        Temperatura temp = new Temperatura(valor, unidad, fecha);

        System.out.println("\nRegistro de temperatura:");
        System.out.println("Fecha: " + temp.getFecha());
        System.out.println("Temperatura original: " + temp.getValorOriginal() + " " + temp.getUnidadOriginal());
        System.out.println("Temperatura convertida: " + temp.getValorConvertido() + " " + temp.getUnidadConvertida());
        System.out.println("¿Es extrema?_: " + temp.esExtrema());
    }
}

