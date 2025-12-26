package org.example;

public class BankService {

    public int transfer(int balance, int amount) {
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance");
        }
        return balance - amount;
    }
}
