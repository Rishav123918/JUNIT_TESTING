package org.example;

public class AccountService {
    public int deposit(int balance, int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid deposit amount");
        }
        return balance + amount;
    }

    public int withdraw(int balance, int amount) {
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance");
        }
        return balance - amount;
    }
}
