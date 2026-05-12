package org.example.atmproject;

import java.util.ArrayList;

public class BankDatabase {

    private static ArrayList<Account> accounts = new ArrayList<>();

    static {
        accounts.add(new Account(12345, 54321, 1000));
        accounts.add(new Account(11111, 12345, 500));
    }

    public Account authenticateUser(int accountNumber, int pin) {

        for (Account account : accounts) {
            if (account.getAccountNumber() == accountNumber
                    && account.validatePin(pin)) {
                return account;
            }
        }

        return null;
    }

    public Account getAccount(int accountNumber) {

        for (Account account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }

        return null;
    }
}