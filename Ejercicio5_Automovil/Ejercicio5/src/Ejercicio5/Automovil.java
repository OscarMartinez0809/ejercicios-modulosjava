package Ejercicio5;

public class Automovil
{
    private String marca;
    private int anioFabricacion;
    private int velocidadMaxima;

    public Automovil(String marca, int anioFabricacion, int velocidadMaxima)
    {
        this.marca = marca;
        this.anioFabricacion = anioFabricacion;
        this.velocidadMaxima = velocidadMaxima;
    }

    public String encender()
    {
        if (anioFabricacion >= 1995)
        {
            return "Encendido exitoso.";
        } else
        {
            return "Falla al encender: vehículo demasiado antiguo.";
        }
    }

    public int calcularAntiguedad(int anioActual)
    {
        return anioActual - anioFabricacion;
    }
}

