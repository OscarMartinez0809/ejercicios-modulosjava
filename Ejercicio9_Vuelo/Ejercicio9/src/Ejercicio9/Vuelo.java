package Ejercicio9;

public class Vuelo
{
    private String codigo;
    private int capacidadMaxima;
    private int asientosReservados;

    public Vuelo(String codigo, int capacidadMaxima, int asientosIniciales)
    {
        this.codigo = codigo;
        this.capacidadMaxima = capacidadMaxima;
        this.asientosReservados = Math.min(asientosIniciales, capacidadMaxima);
    }

    // Reservar varios asientos a la vez
    public void reservarAsientos(int cantidad)
    {
        if (asientosReservados + cantidad <= capacidadMaxima)
        {
            asientosReservados += cantidad;
            System.out.println("Reserva realizada de " + cantidad + " asiento(s).");
        } else
        {
            int disponibles = capacidadMaxima - asientosReservados;
            if (disponibles > 0)
            {
                System.out.println("Solo se pudieron reservar " + disponibles + " asiento(s). Vuelo completo.");
                asientosReservados = capacidadMaxima;
            } else
            {
                System.out.println("No se puede reservar: vuelo completo.");
            }
        }
    }

    public int getAsientosDisponibles()
    {
        return capacidadMaxima - asientosReservados;
    }

    public double calcularPorcentajeOcupacion()
    {
        return (asientosReservados * 100.0) / capacidadMaxima;
    }

    public int getAsientosReservados()
    {
        return asientosReservados;
    }

    public String getCodigo()
    {
        return codigo;
    }

    public int getCapacidadMaxima()
    {
        return capacidadMaxima;
    }
}
