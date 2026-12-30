package com.fintrack.validation;

import com.fintrack.model.Transaction;

public abstract class AbstractTransactionValidator implements TransactionValidator {

    private TransactionValidator next;

    @Override
    public void setNext(TransactionValidator next) {
        this.next = next;
    }

    protected void validateNext(Transaction transaction) {
        if (next != null) {
            next.validate(transaction);
        }
    }
}
