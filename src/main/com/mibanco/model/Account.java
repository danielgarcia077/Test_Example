package com.mibanco.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Account {
    private String user;
    private String password;
    private double balance;

    public Account(String user, String password) {
        this.user = user;
        this.password = password;
        this.balance = 0.0; // El saldo inicia en $0 según las instrucciones
    }

    // Método para depositar
    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println("Depósito exitoso. Nuevo saldo de " + this.user + ": $" + this.balance);
        } else {
            System.out.println("Depósito fallido: La cantidad debe ser mayor a 0.");
        }
    }

    // Método para retirar (Verificando fondos)
    public void withdraw(double amount) {
        if (amount > 0 && this.balance >= amount) {
            this.balance -= amount;
            System.out.println("Retiro exitoso. Nuevo saldo de " + this.user + ": $" + this.balance);
        } else {
            System.out.println("Retiro fallido para " + this.user + ": Fondos insuficientes o cantidad inválida.");
        }
    }

    // Método para transferir (Verificando fondos e interactuando con otra cuenta)
    public void transfer(Account targetAccount, double amount) {
        if (amount > 0 && this.balance >= amount) {
            this.balance -= amount;
            // Aquí usamos el método deposit de la OTRA cuenta para sumarle el dinero
            targetAccount.setBalance(targetAccount.getBalance() + amount); 
            System.out.println("Transferencia exitosa de $" + amount + " a la cuenta " + targetAccount.getUser() + ".");
            System.out.println("Tu nuevo saldo es: $" + this.balance);
        } else {
            System.out.println("Transferencia fallida: Fondos insuficientes o cantidad inválida.");
        }
    }
}