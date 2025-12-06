package Ejercicio10;

import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la longitud máxima permitida: ");
        int max = sc.nextInt();

        System.out.print("Ingrese el identificador del módulo: ");
        String id = sc.nextLine();

        System.out.print("Ingrese la cadena de texto inicial: ");
        String texto = sc.nextLine();


        sc.nextLine();

        CadenaTexto cadena = new CadenaTexto(texto, id, max);

        System.out.println("\nTexto actual: " + cadena.getTexto());
        System.out.println("Espacios en blanco: " + cadena.contarEspacios());

        System.out.print("\n¿Desea agregar un prefijo? (si/no): ");
        String respuesta = sc.nextLine().toLowerCase();

        if (respuesta.equals("si"))
        {
            System.out.print("Ingrese el prefijo: ");
            String prefijo = sc.nextLine();
            cadena.agregarPrefijo(prefijo);

            System.out.println("\nTexto actualizado: " + cadena.getTexto());
            System.out.println("Espacios en blanco: " + cadena.contarEspacios());
        }
    }
}

