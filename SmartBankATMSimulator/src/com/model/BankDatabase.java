package com.model;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class BankDatabase {

    // In-memory database
    private static Map<Long, Account> accounts = new HashMap<>();

    // Static block → runs when program starts
    static {

        Account a1 = new Account(1001, "Yaswanth", 1234, 50000);
        Account a2 = new Account(1002, "Rahul", 2222, 30000);
        Account a3 = new Account(1003, "Priya", 3333, 70000);
        Account a4 = new Account(1004, "Kiran", 4444, 15000);

        accounts.put(a1.getAccountNumber(), a1);
        accounts.put(a2.getAccountNumber(), a2);
        accounts.put(a3.getAccountNumber(), a3);
        accounts.put(a4.getAccountNumber(), a4);
    }

    // Get account by account number
    public static Account getAccount(long accNo) {
        return accounts.get(accNo);
    }

    // Check if account exists
    public static boolean accountExists(long accNo) {
        return accounts.containsKey(accNo);
    }

    // Add new account (Admin feature)
    public static void addAccount(Account account) {
        accounts.put(account.getAccountNumber(), account);
    }

    // Delete account (Admin feature)
    public static void deleteAccount(long accNo) {
        accounts.remove(accNo);
    }

    // Get all accounts (Admin view)
    public static Collection<Account> getAllAccounts() {
        return accounts.values();
    }
}
