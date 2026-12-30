package com.fintrack.validation;

import com.fintrack.model.Transaction;
import com.fintrack.service.TransactionService;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class TransactionValidationTest {

    private final TransactionService service = new TransactionService();

    @Test
    void shouldApproveValidTransaction() {
        Transaction transaction = new Transaction(
                "Compra no mercado",
                new BigDecimal("150.00"),
                "Alimentação",
                "EXPENSE"
        );

        Transaction result = service.validateAndRegister(transaction);

        assertEquals("EXPENSE", result.getType());
        assertEquals(new BigDecimal("150.00"), result.getAmount());
    }

    @Test
    void shouldRejectZeroOrNegativeAmount() {
        Transaction transaction = new Transaction(
                "Compra",
                BigDecimal.ZERO,
                "Alimentação",
                "EXPENSE"
        );

        assertThrows(IllegalArgumentException.class,
                () -> service.validateAndRegister(transaction));
    }

    @Test
    void shouldRejectMissingCategory() {
        Transaction transaction = new Transaction(
                "Compra",
                new BigDecimal("50.00"),
                " ",
                "EXPENSE"
        );

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> service.validateAndRegister(transaction)
        );

        assertEquals("A categoria é obrigatória.", exception.getMessage());
    }
}
