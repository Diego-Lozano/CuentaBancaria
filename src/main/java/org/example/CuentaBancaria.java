package org.example;

public class CuentaBancaria {

    private double saldo;

    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Se depositaron " + cantidad + ". Saldo actual: " + saldo);
        } else {
            System.out.println("La cantidad a depositar debe ser positiva.");
        }
    }

    public void retirar(double cantidad) {
        if (cantidad > 0) {
            if (cantidad <= saldo) {
                saldo -= cantidad;
                System.out.println("Se retiraron " + cantidad + ". Saldo actual: " + saldo);
            } else {
                System.out.println("No hay suficiente saldo para realizar el retiro.");
            }
        } else {
            System.out.println("La cantidad a retirar debe ser positiva.");
        }
    }

    public double getSaldo() {
        return saldo;
    }
}