package Ejercicio3;

import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresar  la etiqueta del rectángulo: ");
        String etiqueta = sc.nextLine();

        System.out.print("Ingresar la base del rectángulo: ");
        double base = sc.nextDouble();

        System.out.print("Ingresar la altura del rectángulo: ");
        double altura = sc.nextDouble();
        sc.nextLine();



        Rectangulo r = new Rectangulo(base, altura, etiqueta);

        System.out.println("\nEtiqueta: " + r.getEtiqueta());
        System.out.println("Área total: " + r.calcularArea());
        System.out.println("Perímetro: " + r.calcularPerimetro());
    }
}

