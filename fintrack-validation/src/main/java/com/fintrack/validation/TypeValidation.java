package com.fintrack.validation;

import com.fintrack.model.Transaction;

import java.util.Set;

public class TypeValidation extends AbstractTransactionValidator {

    private static final Set<String> VALID_TYPES = Set.of("INCOME", "EXPENSE");

    @Override
    public void validate(Transaction transaction) {
        if (transaction.getType() == null
                || !VALID_TYPES.contains(transaction.getType().toUpperCase())) {
            throw new IllegalArgumentException("O tipo deve ser INCOME ou EXPENSE.");
        }

        validateNext(transaction);
    }
}
