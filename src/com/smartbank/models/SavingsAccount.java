package com.smartbank.models;

public class SavingsAccount extends Account {

    public SavingsAccount(String accountNumber, String customerName, double balance) {
        super(accountNumber, customerName, balance);
    }

    @Override
    public double calculateMonthlyInterest() {
        return balance * 0.04 / 12;
    }

    public void applyCashback(String type) {
        if ("FESTIVE".equalsIgnoreCase(type)) {
            balance += 50;
        }
    }

    public void applyCashback(String type, double percent) {
        if ("SPECIAL".equalsIgnoreCase(type)) {
            balance += balance * (percent / 100);
        }
    }

    public void exclusiveSavingsMethod() {
        System.out.println("Exclusive method for SavingsAccount.");
    }
}