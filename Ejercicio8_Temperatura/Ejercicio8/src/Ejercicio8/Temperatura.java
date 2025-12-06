package Ejercicio8;

public class Temperatura
{
    private double valorOriginal;
    private String unidadOriginal;
    private double valorConvertido;
    private String unidadConvertida;
    private String fecha;

    public Temperatura(double valor, String unidad, String fecha)
    {
        this.valorOriginal = valor;
        this.unidadOriginal = unidad;
        this.fecha = fecha;
        convertir();
    }

    private void convertir()
    {
        if (unidadOriginal.equalsIgnoreCase("Celsius"))
        {
            valorConvertido = (valorOriginal * 9 / 5) + 32;
            unidadConvertida = "Fahrenheit";
        } else if (unidadOriginal.equalsIgnoreCase("Fahrenheit"))
        {
            valorConvertido = (valorOriginal - 32) * 5 / 9;
            unidadConvertida = "Celsius";
        }
    }

    public String esExtrema()
    {
        if (unidadOriginal.equalsIgnoreCase("Celsius") && valorOriginal > 40)
        {
            return "Sí es extrema";
        } else
        {
            return "No es extrema";
        }
    }

    public double getValorOriginal()
    {
        return valorOriginal;
    }

    public String getUnidadOriginal()
    {
        return unidadOriginal;
    }

    public double getValorConvertido()
    {
        return valorConvertido;
    }

    public String getUnidadConvertida()
    {
        return unidadConvertida;
    }

    public String getFecha()
    {
        return fecha;
    }
}

