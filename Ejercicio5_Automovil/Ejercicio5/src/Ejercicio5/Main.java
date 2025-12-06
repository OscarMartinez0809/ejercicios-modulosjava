package Ejercicio5;

import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Marca del vehículo: ");
        String marca = sc.nextLine();

        System.out.print("Año de fabricación: ");
        int anioFabricacion = sc.nextInt();

        System.out.print("Velocidad máxima (km/h): ");
        int velocidadMaxima = sc.nextInt();

        Automovil auto = new Automovil(marca, anioFabricacion, velocidadMaxima);

        System.out.println("\nResultado del encendido:");
        System.out.println(auto.encender());

        System.out.print("\nIngrese el año actual para calcular antigüedad: ");
        int anioActual = sc.nextInt();
        System.out.println("Antigüedad del vehículo: " + auto.calcularAntiguedad(anioActual) + " años");
    }
}

