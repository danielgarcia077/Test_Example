package com.mibanco.model;

import java.util.HashMap;
import java.util.Map;

public class Bank {
    // Usamos un Mapa (Diccionario) para buscar las cuentas fácilmente por el nombre de usuario
    private Map<String, Account> accounts;

    public Bank() {
        this.accounts = new HashMap<>();
    }

    // Método para iniciar sesión (Requerimiento 1)
    public boolean authenticate(String username, String password) {
        // Administrador "hardcoded" (quemado en el código)
        if (username.equals("admin") && password.equals("admin123")) {
            return true;
        }
        
        // Verificación para usuarios normales
        Account account = accounts.get(username);
        if (account != null && account.getPassword().equals(password)) {
            return true;
        }
        
        return false;
    }

    public boolean isAdmin(String username) {
        return username.equals("admin");
    }

    // Método para que el admin cree cuentas nuevas (Requerimiento 1)
    public void addAccount(String username, String password) {
        if (accounts.containsKey(username)) {
            System.out.println("Error: El usuario ya existe.");
        } else if (username.equals("admin")) {
            System.out.println("Error: No puedes crear una cuenta llamada 'admin'.");
        } else {
            Account newAccount = new Account(username, password);
            accounts.put(username, newAccount);
            System.out.println("Éxito: Cuenta de usuario '" + username + "' creada con saldo de $0.0.");
        }
    }

    // Método para obtener una cuenta (necesario para las transferencias)
    public Account getAccount(String username) {
        return accounts.get(username);
    }
}