package com.smartbank.transactions;

import com.smartbank.interfaces.TransactionProcessor;
import com.smartbank.interfaces.Logger;

public class CardTransaction implements TransactionProcessor, Logger {
    @Override
    public void process(double amount) {
        if (TransactionProcessor.validate(amount)) {
            logInfo("Card transaction of Rs" + amount + " processed.");
        }
    }

    @Override
    public boolean refund(double amount) {
        if (TransactionProcessor.validate(amount)) {
            logInfo("Card refund of Rs" + amount + " successful.");
            return true;
        }
        return false;
    }
}