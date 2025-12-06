package Ejercicio2;
public class Producto
{
    private String referencia;
    private int cantidad;
    private double precioUnitario;

    public Producto(String referencia, int cantidadInicial, double precioUnitario)
    {
        this.referencia = referencia;
        this.cantidad = cantidadInicial;
        this.precioUnitario = precioUnitario;
    }

    public void entradaMercancia(int cantidadEntrada)
    {
        cantidad += cantidadEntrada;
    }

    public int getCantidad()
    {
        return cantidad;
    }

    public double calcularValorTotal()
    {
        return cantidad * precioUnitario;
    }

    public double getPrecioUnitario()
    {
        return precioUnitario;
    }
}


