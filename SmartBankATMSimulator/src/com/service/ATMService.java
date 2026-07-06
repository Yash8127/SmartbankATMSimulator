package com.service;

public interface ATMService {

    boolean login(long accountNumber, int pin);

    void deposit(double amount);

    void withdraw(double amount);

    void transfer(long receiverAccountNumber, double amount);

    void checkBalance();

    void miniStatement();

    void changePin(int oldPin, int newPin);

    void logout();
}
