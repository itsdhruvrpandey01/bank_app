package com.aurionpro.model;

import java.sql.Timestamp;

public class PassBookEntry {
    private Timestamp entryTime;
    private double balanceAfterTxn;
    private String transactionType;
    private double amount;
    private String description;

    // Constructors
    public PassBookEntry() {}

    public PassBookEntry(Timestamp entryTime, double balanceAfterTxn, String transactionType, double amount, String description) {
        this.entryTime = entryTime;
        this.balanceAfterTxn = balanceAfterTxn;
        this.transactionType = transactionType;
        this.amount = amount;
        this.description = description;
    }

    // Getters and Setters
    public Timestamp getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(Timestamp entryTime) {
        this.entryTime = entryTime;
    }

    public double getBalanceAfterTxn() {
        return balanceAfterTxn;
    }

    public void setBalanceAfterTxn(double balanceAfterTxn) {
        this.balanceAfterTxn = balanceAfterTxn;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
