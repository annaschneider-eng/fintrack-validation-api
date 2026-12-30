package com.fintrack.validation;

import com.fintrack.model.Transaction;

public class CategoryValidation extends AbstractTransactionValidator {

    @Override
    public void validate(Transaction transaction) {
        if (transaction.getCategory() == null || transaction.getCategory().isBlank()) {
            throw new IllegalArgumentException("A categoria é obrigatória.");
        }

        validateNext(transaction);
    }
}
