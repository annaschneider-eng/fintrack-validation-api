package com.fintrack.validation;

import com.fintrack.model.Transaction;

/**
 * Contrato comum dos validadores.
 * Cada validador executa sua regra e, se estiver tudo certo,
 * encaminha a transação para o próximo da cadeia.
 */
public interface TransactionValidator {

    void setNext(TransactionValidator next);

    void validate(Transaction transaction);
}
