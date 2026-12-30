package com.fintrack.validation;

import com.fintrack.model.Transaction;
import org.springframework.stereotype.Component;

public class ValueValidation extends AbstractTransactionValidator {

    @Override
    public void validate(Transaction transaction) {
        if (transaction.getAmount() == null || transaction.getAmount().signum() <= 0) {
            throw new IllegalArgumentException("O valor deve ser maior que zero.");
        }

        validateNext(transaction);
    }
}
