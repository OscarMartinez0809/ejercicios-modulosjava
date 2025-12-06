package Ejercicio6;

public class Empleado
{
    private String clave;
    private double salarioMensual;
    private double porcentajeImpuestos;

    public Empleado(String clave, double salarioMensual, double porcentajeImpuestos)
    {
        this.clave = clave;
        this.salarioMensual = salarioMensual;
        this.porcentajeImpuestos = porcentajeImpuestos;
    }

    public double calcularSalarioNeto()
    {
        return salarioMensual - (salarioMensual * porcentajeImpuestos / 100);
    }

    public void aplicarAumento(double porcentajeAumento)
    {
        salarioMensual += salarioMensual * porcentajeAumento / 100;
    }

    public double getSalarioMensual()
    {
        return salarioMensual;
    }

    public String getClave()
    {
        return clave;
    }

    public double getPorcentajeImpuestos()
    {
        return porcentajeImpuestos;
    }
}

