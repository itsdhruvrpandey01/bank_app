package com.aurionpro.model;

import java.sql.Timestamp;

public class Payment {
	private int id;
    private int accountId;       // FK to Account
    private int transactionId;   // FK to Transaction
    private String paymentMode;  // e.g., UPI, NEFT
    private double amount;
    private String merchant;
    private Timestamp paymentTime;
    
	public Payment(int id, int accountId, int transactionId, String paymentMode, double amount, String merchant) {
		super();
		this.id = id;
		this.accountId = accountId;
		this.transactionId = transactionId;
		this.paymentMode = paymentMode;
		this.amount = amount;
		this.merchant = merchant;
	}
	public Payment() {
		super();
		// TODO Auto-generated constructor stub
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
	public String getPaymentMode() {
		return paymentMode;
	}
	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public String getMerchant() {
		return merchant;
	}
	public void setMerchant(String merchant) {
		this.merchant = merchant;
	}
	public Timestamp getPaymentTime() {
		return paymentTime;
	}
	public void setPaymentTime(Timestamp paymentTime) {
		this.paymentTime = paymentTime;
	}
}