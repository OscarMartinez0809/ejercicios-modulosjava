package Ejercicio10;

public class CadenaTexto
{
    private String texto;
    private String identificador;
    private int longitudMaxima;

    public CadenaTexto(String texto, String identificador, int longitudMaxima)
    {
        this.texto = texto;
        this.identificador = identificador;
        this.longitudMaxima = longitudMaxima;
    }

    public void agregarPrefijo(String prefijo)
    {
        String nuevaCadena = prefijo + texto;
        if (nuevaCadena.length() <= longitudMaxima)
        {
            texto = nuevaCadena;
            System.out.println("Prefijo añadido correctamente.");
        } else
        {
            System.out.println("No se puede añadir el prefijo: excede la longitud máxima permitida.");
        }
    }

    public int contarEspacios()
    {
        int contador = 0;
        for (char c : texto.toCharArray())
        {
            if (c == ' ')
            {
                contador++;
            }
        }
        return contador;
    }

    public String getTexto()
    {
        return texto;
    }

    public String getIdentificador()
    {
        return identificador;
    }

    public int getLongitudMaxima()
    {
        return longitudMaxima;
    }
}

