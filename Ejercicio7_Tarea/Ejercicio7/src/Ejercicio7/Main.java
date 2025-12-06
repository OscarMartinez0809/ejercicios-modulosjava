package Ejercicio7;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Descripción de la tarea: ");
        String descripcion = sc.nextLine();

        System.out.print("Prioridad (Baja, Media, Alta): ");
        String prioridad = sc.nextLine();

        Tarea tarea = new Tarea(descripcion, prioridad);

        System.out.println("\nEstado inicial:");
        System.out.println("Completada: " + (tarea.isCompletada() ? "Sí" : "No"));
        System.out.println("Urgencia: " + tarea.esUrgente());

        System.out.print("\n¿Desea marcar la tarea como completada? (si/no): ");
        String respuesta = sc.nextLine().toLowerCase();

        if (respuesta.equals("si")) {
            tarea.completar();
        }

        System.out.println("\nEstado final:");
        System.out.println("Completada: " + (tarea.isCompletada() ? "Sí" : "No"));
        System.out.println("Urgencia: " + tarea.esUrgente());
    }
}
