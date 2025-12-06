package Ejercicio1;
public class Libro
{
    private String id;
    private String autor;
    private boolean disponible;

    public Libro(String id, String autor)
    {
        this.id = id;
        this.autor = autor;
        this.disponible = true;
    }

    public void reservar() { this.disponible = false; }
    public boolean esAptoPrestamo(int aniosPublicacion)
    {
        return aniosPublicacion <= 5;
    }

    public boolean isDisponible() { return disponible; }
}


