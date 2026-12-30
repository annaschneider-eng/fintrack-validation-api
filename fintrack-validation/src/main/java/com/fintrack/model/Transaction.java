package com.fintrack.model;

import java.math.BigDecimal;

public class Transaction {

    private String description;
    private BigDecimal amount;
    private String category;
    private String type;

    public Transaction() {
    }

    public Transaction(String description, BigDecimal amount, String category, String type) {
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
