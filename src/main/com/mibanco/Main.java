package com.mibanco;

import com.mibanco.model.Account;
import com.mibanco.model.Bank;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Scanner scanner = new Scanner(System.in);
        boolean appRunning = true;

        System.out.println("=== BIENVENIDO A MIBANCO APP ===");

        while (appRunning) {
            System.out.println("\n--- INICIO DE SESIÓN ---");
            System.out.print("Usuario: ");
            String username = scanner.nextLine();
            System.out.print("Contraseña: ");
            String password = scanner.nextLine();

            if (bank.authenticate(username, password)) {
                System.out.println("\n¡Inicio de sesión exitoso!");
                
                if (bank.isAdmin(username)) {
                    adminMenu(bank, scanner);
                } else {
                    userMenu(bank.getAccount(username), bank, scanner);
                }
            } else {
                System.out.println("Credenciales incorrectas. Intente de nuevo.");
            }
        }
        scanner.close();
    }

    // Menú exclusivo para el Administrador
    private static void adminMenu(Bank bank, Scanner scanner) {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n--- MENÚ ADMIN ---");
            System.out.println("1. Crear nueva cuenta de usuario");
            System.out.println("2. Cerrar sesión");
            System.out.print("Elige una opción: ");
            String option = scanner.nextLine();

            if (option.equals("1")) {
                System.out.print("Nuevo nombre de usuario: ");
                String newUsername = scanner.nextLine();
                System.out.print("Nueva contraseña: ");
                String newPassword = scanner.nextLine();
                bank.addAccount(newUsername, newPassword);
            } else if (option.equals("2")) {
                loggedIn = false;
            } else {
                System.out.println("Opción no válida.");
            }
        }
    }

    // Menú para los usuarios normales
    private static void userMenu(Account account, Bank bank, Scanner scanner) {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n--- MENÚ USUARIO (" + account.getUser() + ") ---");
            System.out.println("Saldo actual: $" + account.getBalance());
            System.out.println("1. Depositar dinero");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Transferir dinero");
            System.out.println("4. Cerrar sesión");
            System.out.print("Elige una opción: ");
            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    System.out.print("Cantidad a depositar: ");
                    double depAmount = Double.parseDouble(scanner.nextLine());
                    account.deposit(depAmount);
                    break;
                case "2":
                    System.out.print("Cantidad a retirar: ");
                    double withAmount = Double.parseDouble(scanner.nextLine());
                    account.withdraw(withAmount);
                    break;
                case "3":
                    System.out.print("Usuario destino: ");
                    String targetUser = scanner.nextLine();
                    Account targetAccount = bank.getAccount(targetUser);
                    
                    if (targetAccount != null && !targetUser.equals(account.getUser())) {
                        System.out.print("Cantidad a transferir: ");
                        double transAmount = Double.parseDouble(scanner.nextLine());
                        account.transfer(targetAccount, transAmount);
                    } else {
                        System.out.println("Error: Cuenta destino no encontrada o inválida.");
                    }
                    break;
                case "4":
                    loggedIn = false;
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }
}