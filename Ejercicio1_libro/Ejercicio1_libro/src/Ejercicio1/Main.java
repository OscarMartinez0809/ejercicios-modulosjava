package Ejercicio1;

import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresar ID del libro: ");
        String id = sc.nextLine();
        System.out.print("Ingresar autor: ");
        String autor = sc.nextLine();
        System.out.print("Ingresar año publicación: ");
        int anios = sc.nextInt();

        Libro libro = new Libro(id, autor);
        System.out.println("Libre para  préstamo " + libro.esAptoPrestamo(anios));
        libro.reservar();
        System.out.println("Estado: " + (libro.isDisponible() ? "Disponible" : "Reservado"));
    }
}


