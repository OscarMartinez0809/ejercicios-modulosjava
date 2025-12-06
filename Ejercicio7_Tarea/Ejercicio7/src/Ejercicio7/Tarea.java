package Ejercicio7;

public class Tarea {
    private String descripcion;
    private String prioridad;
    private boolean completada;

    public Tarea(String descripcion, String prioridad) {
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.completada = false;
    }

    public void completar() {
        completada = true;
    }

    public String esUrgente() {
        if (prioridad.equalsIgnoreCase("Alta") && !completada) {
            return "Sí es urgente";
        } else {
            return "No es urgente";
        }
    }

    public boolean isCompletada() {
        return completada;
    }
}

