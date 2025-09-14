package org.example;

public class Main {

    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria();

        cuenta.depositar(500);
        cuenta.retirar(200);

        System.out.println("Saldo final: " + cuenta.getSaldo());

        System.out.println("\nIntentando retirar 400...");
        cuenta.retirar(400);
    }
}