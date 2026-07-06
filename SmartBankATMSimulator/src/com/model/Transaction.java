package com.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private String transactionId;
    private String type; // DEPOSIT / WITHDRAW / TRANSFER
    private double amount;
    private String dateTime;
    private double balanceAfter;

    // Constructor
    public Transaction(String transactionId, String type, double amount, double balanceAfter) {
        this.transactionId = transactionId;
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;

        // auto set current date & time
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        this.dateTime = LocalDateTime.now().format(formatter);
    }

    // Getters
    public String getTransactionId() {
        return transactionId;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getDateTime() {
        return dateTime;
    }

    public double getBalanceAfter() {
        return balanceAfter;
    }

    // toString (for mini statement)
    @Override
    public String toString() {
        return "TxnID: " + transactionId +
               " | Type: " + type +
               " | Amount: ₹" + amount +
               " | Date: " + dateTime +
               " | Balance: ₹" + balanceAfter;
    }
}

