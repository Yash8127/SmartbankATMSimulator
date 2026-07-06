package com.service;

import com.model.*;
import java.util.UUID;

public class ATMServiceImpl implements ATMService {

    private Account currentAccount;

    // LOGIN
    @Override
    public boolean login(long accountNumber, int pin) {

        if (!BankDatabase.accountExists(accountNumber)) {
            System.out.println("Account not found!");
            return false;
        }

        Account account = BankDatabase.getAccount(accountNumber);

        if (account.isBlocked()) {
            System.out.println("Account is blocked!");
            return false;
        }

        if (account.getPin() == pin) {
            currentAccount = account;
            System.out.println("Login successful. Welcome " + account.getHolderName());
            return true;
        } else {
            System.out.println("Incorrect PIN!");
            return false;
        }
    }

    // DEPOSIT
    @Override
    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return;
        }

        currentAccount.deposit(amount);

        Transaction txn = new Transaction(
                generateTxnId(),
                "DEPOSIT",
                amount,
                currentAccount.getBalance()
        );

        currentAccount.addTransaction(txn);

        System.out.println("Deposit successful!");
    }

    // WITHDRAW
    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return;
        }

        if (amount > currentAccount.getBalance()) {
            System.out.println("Insufficient balance!");
            return;
        }

        currentAccount.withdraw(amount);

        Transaction txn = new Transaction(
                generateTxnId(),
                "WITHDRAW",
                amount,
                currentAccount.getBalance()
        );

        currentAccount.addTransaction(txn);

        System.out.println("Withdrawal successful!");
    }

    // TRANSFER
    @Override
    public void transfer(long receiverAccountNumber, double amount) {

        if (!BankDatabase.accountExists(receiverAccountNumber)) {
            System.out.println("Receiver account not found!");
            return;
        }

        if (receiverAccountNumber == currentAccount.getAccountNumber()) {
            System.out.println("Cannot transfer to same account!");
            return;
        }

        if (amount <= 0 || amount > currentAccount.getBalance()) {
            System.out.println("Invalid transfer amount!");
            return;
        }

        Account receiver = BankDatabase.getAccount(receiverAccountNumber);

        // Deduct sender
        currentAccount.withdraw(amount);

        // Add to receiver
        receiver.deposit(amount);

        // Sender transaction
        Transaction senderTxn = new Transaction(
                generateTxnId(),
                "TRANSFER_SENT",
                amount,
                currentAccount.getBalance()
        );
        currentAccount.addTransaction(senderTxn);

        // Receiver transaction
        Transaction receiverTxn = new Transaction(
                generateTxnId(),
                "TRANSFER_RECEIVED",
                amount,
                receiver.getBalance()
        );
        receiver.addTransaction(receiverTxn);

        System.out.println("Transfer successful!");
    }

    // CHECK BALANCE
    @Override
    public void checkBalance() {
        System.out.println("Current Balance: ₹" + currentAccount.getBalance());
    }

    // MINI STATEMENT
    @Override
    public void miniStatement() {
        if (currentAccount.getTransactions().isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        System.out.println("---- Transaction History ----");
        for (Transaction txn : currentAccount.getTransactions()) {
            System.out.println(txn);
        }
    }

    // CHANGE PIN
    @Override
    public void changePin(int oldPin, int newPin) {

        if (currentAccount.getPin() != oldPin) {
            System.out.println("Incorrect old PIN!");
            return;
        }

        currentAccount.setPin(newPin);
        System.out.println("PIN changed successfully!");
    }

    // LOGOUT
    @Override
    public void logout() {
        currentAccount = null;
        System.out.println("Logged out successfully.");
    }

    // Helper method
    private String generateTxnId() {
        return "TXN" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
    }
}
