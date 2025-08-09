package com.smartbank;

import com.smartbank.constants.BankConstants;
import com.smartbank.enums.AccountType;
import com.smartbank.interfaces.InterestCalculator;
import com.smartbank.interfaces.TransactionProcessor;
import com.smartbank.models.Account;
import com.smartbank.models.CurrentAccount;
import com.smartbank.models.SavingsAccount;
import com.smartbank.transactions.CardTransaction;
import com.smartbank.transactions.UPITransaction;
import com.smartbank.util.MessageUtil;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {


        Account acc = new SavingsAccount("HDFC001", "Tanish", 99000);
        acc.printAccountDetails();


        if (acc instanceof SavingsAccount) {
            ((SavingsAccount) acc).applyCashback("SPECIAL", 10);
            ((SavingsAccount) acc).exclusiveSavingsMethod();
        }


        AccountType type = AccountType.SAVINGS;
        switch (type) {
            case SAVINGS:
                System.out.println("SAVINGS: Earns interest, limited transactions.");
                break;
            case CURRENT:
                System.out.println("CURRENT: No interest, unlimited transactions.");
                break;
            case LOAN:
                System.out.println("LOAN: High interest, fixed payments.");
                break;
        }


        for (AccountType at : AccountType.values()) {
            System.out.println(at.name() + " - Interest Rate: " + at.getInterestRate() + "%");
        }


        InterestCalculator simpleInterest = (p, r, y) -> (p * r * y) / 100;
        System.out.println("Simple Interest: " + simpleInterest.calculate(10000, 5, 2));


        InterestCalculator compoundInterest = (p, r, y) ->
                p * Math.pow(1 + r / 100, y) - p;
        System.out.println("Compound Interest: " + compoundInterest.calculate(10000, 5, 2));


        MessageUtil.printMessages("Welcome to SmartBank", "Start banking smarter");


        List<TransactionProcessor> transactions = new ArrayList<>();
        transactions.add(new UPITransaction());
        transactions.add(new UPITransaction());
        transactions.add(new CardTransaction());


        transactions.forEach(t -> t.refund(100));


        transactions.stream()
                .filter(t -> t.refund(50))
                .map(t -> t.getClass().getSimpleName())
                .forEach(name -> System.out.println("Refund successful in: " + name));


        long upiCount = transactions.stream()
                .filter(t -> t instanceof UPITransaction)
                .count();
        System.out.println("Number of UPI Transactions: " + upiCount);

        System.out.println("Bank Name: " + BankConstants.BANK_NAME);
        System.out.println("IFSC Code: " + BankConstants.IFSC_CODE);
    }
}