package com.mibanco.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    @Test
    public void testDeposit() {
        Account account = new Account("pepe", "pass");
        account.deposit(100.0);
        // Verificamos si 100.0 es igual al saldo real de la cuenta
        assertEquals(100.0, account.getBalance(), "El saldo debería ser 100.0 después de depositar.");
    }

    @Test
    public void testWithdrawWithSufficientFunds() {
        Account account = new Account("ana", "pass");
        account.deposit(200.0); 
        account.withdraw(50.0); 
        assertEquals(150.0, account.getBalance(), "El saldo debería ser 150.0 después de retirar 50.0.");
    }

    @Test
    public void testWithdrawWithInsufficientFunds() {
        Account account = new Account("juan", "pass");
        account.deposit(50.0);
        account.withdraw(100.0); // Intentamos retirar de más
        // El saldo debe quedarse igual (50.0) porque el retiro debió fallar
        assertEquals(50.0, account.getBalance(), "El saldo no debe cambiar si no hay fondos suficientes.");
    }

    @Test
    public void testTransfer() {
        Account account1 = new Account("origen", "pass");
        Account account2 = new Account("destino", "pass");
        
        account1.deposit(300.0);
        account1.transfer(account2, 100.0);
        
        // Verificamos que a uno se le restó y al otro se le sumó
        assertEquals(200.0, account1.getBalance(), "A la cuenta origen se le debieron descontar 100.0");
        assertEquals(100.0, account2.getBalance(), "A la cuenta destino se le debieron sumar 100.0");
    }
}