package com.model;

import java.util.ArrayList;
import java.util.List;

public class Account {

    private long accountNumber;
    private String holderName;
    private int pin;
    private double balance;
    private boolean isBlocked;
    private double dailyWithdrawAmount;
    private List<Transaction> transactions;

    // Constructor
    public Account(long accountNumber, String holderName, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.pin = pin;
        this.balance = balance;
        this.isBlocked = false;
        this.dailyWithdrawAmount = 0.0;
        this.transactions = new ArrayList<>();
    }

    // Getters
    public long getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public int getPin() {
        return pin;
    }

    public double getBalance() {
        return balance;
    }

    public boolean isBlocked() {
        return isBlocked;
    }

    public double getDailyWithdrawAmount() {
        return dailyWithdrawAmount;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    // Setters
    public void setPin(int pin) {
        this.pin = pin;
    }

    public void setBlocked(boolean blocked) {
        isBlocked = blocked;
    }

    public void setDailyWithdrawAmount(double amount) {
        this.dailyWithdrawAmount = amount;
    }

    // Business helper methods (NO validation here)

    public void deposit(double amount) {
        this.balance += amount;
    }

    public void withdraw(double amount) {
        this.balance -= amount;
        this.dailyWithdrawAmount += amount;
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public void resetDailyWithdrawAmount() {
        this.dailyWithdrawAmount = 0.0;
    }

    @Override
    public String toString() {
        return "Account No: " + accountNumber +
               " | Name: " + holderName +
               " | Balance: ₹" + balance +
               " | Blocked: " + isBlocked;
    }
}
