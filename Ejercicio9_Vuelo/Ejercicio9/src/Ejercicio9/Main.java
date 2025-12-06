package Ejercicio9;

import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Código del vuelo: ");
        String codigo = sc.nextLine();

        System.out.print("Capacidad máxima de asientos: ");
        int capacidad = sc.nextInt();

        System.out.print("Cantidad de asientos ya ocupados: ");
        int ocupados = sc.nextInt();
        sc.nextLine();

        Vuelo vuelo = new Vuelo(codigo, capacidad, ocupados);

        String respuesta;
        do {
            System.out.print("\n¿Desea reservar asientos? (si/no): ");
            respuesta = sc.nextLine().toLowerCase();

            if (respuesta.equals("si"))
            {
                System.out.print("¿Cuántos asientos desea reservar?: ");
                int cantidad = sc.nextInt();
                sc.nextLine();

                vuelo.reservarAsientos(cantidad);

                System.out.println("Asientos ocupados: " + vuelo.getAsientosReservados());
                System.out.println("Asientos disponibles: " + vuelo.getAsientosDisponibles());
                System.out.printf("Porcentaje de ocupación: %.2f%%\n", vuelo.calcularPorcentajeOcupacion());
            }
        } while (respuesta.equals("si"));

        System.out.println("\nResumen final del vuelo:");
        System.out.println("Código: " + vuelo.getCodigo());
        System.out.println("Capacidad máxima: " + vuelo.getCapacidadMaxima());
        System.out.println("Asientos reservados: " + vuelo.getAsientosReservados());
        System.out.println("Asientos disponibles: " + vuelo.getAsientosDisponibles());
        System.out.printf("Ocupación final: %.2f%%\n", vuelo.calcularPorcentajeOcupacion());
    }
}
