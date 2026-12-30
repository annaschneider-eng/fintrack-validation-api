package com.fintrack.controller;

import com.fintrack.model.Transaction;
import com.fintrack.service.TransactionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public ResponseEntity<Transaction> create(@RequestBody Transaction transaction) {
        Transaction approved = transactionService.validateAndRegister(transaction);
        return ResponseEntity.status(HttpStatus.CREATED).body(approved);
    }
}
