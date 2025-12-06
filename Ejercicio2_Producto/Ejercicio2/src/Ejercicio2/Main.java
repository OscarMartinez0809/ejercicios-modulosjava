package Ejercicio2;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresar  referencia de almacen: ");
        String referencia = sc.nextLine();

        System.out.print("Ingresar cantidad inicial en almacén: ");
        int cantidadInicial = sc.nextInt();

        System.out.print("Ingresar precio  del producto: ");
        double precio = sc.nextDouble();

        Producto producto = new Producto(referencia, cantidadInicial, precio);

        System.out.println("\nCantidad inicial: " + producto.getCantidad());
        System.out.println("Precio: $" + producto.getPrecioUnitario());
        System.out.println("Valor total: $" + producto.calcularValorTotal());

        System.out.print("\nIngresar nueva cantidad para el  almacén: ");
        int nuevaEntrada = sc.nextInt();
        producto.entradaMercancia(nuevaEntrada);

        System.out.println("\nCantidad actual en stock: " + producto.getCantidad());
        System.out.println("Valor total nuevo: $" + producto.calcularValorTotal());
    }
}


