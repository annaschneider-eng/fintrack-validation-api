package com.fintrack.service;

import com.fintrack.model.Transaction;
import com.fintrack.validation.CategoryValidation;
import com.fintrack.validation.TransactionValidator;
import com.fintrack.validation.TypeValidation;
import com.fintrack.validation.ValueValidation;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionValidator validationChain;

    public TransactionService() {
        // Monta a cadeia na ordem em que as regras serão executadas.
        ValueValidation value = new ValueValidation();
        CategoryValidation category = new CategoryValidation();
        TypeValidation type = new TypeValidation();

        value.setNext(category);
        category.setNext(type);

        this.validationChain = value;
    }

    public Transaction validateAndRegister(Transaction transaction) {
        validationChain.validate(transaction);

        // Neste projeto inicial, não usamos banco de dados.
        // Se passar por todas as validações, devolvemos a transação aprovada.
        transaction.setType(transaction.getType().toUpperCase());
        return transaction;
    }
}
