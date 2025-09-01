package com.aurionpro.model;

import java.sql.Date;

public class Passbook {
	private int id;
    private int accountId;       // FK to Account
    private int transactionId;   // FK to Transaction
    private double balanceAfterTxn;
    private Date entryTime;
	public Passbook() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Passbook(int id, int accountId, int transactionId, double balanceAfterTxn) {
		super();
		this.id = id;
		this.accountId = accountId;
		this.transactionId = transactionId;
		this.balanceAfterTxn = balanceAfterTxn;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getAccountId() {
		return accountId;
	}
	public void setAccountId(int accountId) {
		this.accountId = accountId;
	}
	public int getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}
	public double getBalanceAfterTxn() {
		return balanceAfterTxn;
	}
	public void setBalanceAfterTxn(double balanceAfterTxn) {
		this.balanceAfterTxn = balanceAfterTxn;
	}
	public Date getEntryTime() {
		return entryTime;
	}
	public void setEntryTime(Date entryTime) {
		this.entryTime = entryTime;
	}
}
