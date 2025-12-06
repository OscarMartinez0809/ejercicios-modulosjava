package Ejercicio4;

public class Cuenta
{
    private String numeroCuenta;
    private String titular;
    private double saldo;

    public Cuenta(String numeroCuenta, String titular, double saldoInicial)
    {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void depositar(double cantidad)
    {
        saldo += cantidad;
        System.out.println(" Depósito realizado. Nuevo saldo: $" + saldo);
    }

    public void retirar(double cantidad)
    {
        if (cantidad <= saldo)
        {
            saldo -= cantidad;
            System.out.println(" Retiro realizado. Nuevo saldo: $" + saldo);
        } else
        {
            System.out.println(" No se puede retirar: saldo insuficiente.");
        }
    }

    public double getSaldo()
    {
        return saldo;
    }

    public String getTitular()
    {
        return titular;
    }

    public String getNumeroCuenta()
    {
        return numeroCuenta;
    }
}
