package com.aurionpro.model;

public class SavingsAccount {
	private int id;
    private int accountId;      // FK to Account
    private double minBalance;
	public SavingsAccount(int id, int accountId, double minBalance) {
		super();
		this.id = id;
		this.accountId = accountId;
		this.minBalance = minBalance;
	}
	public SavingsAccount() {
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
	public double getMinBalance() {
		return minBalance;
	}
	public void setMinBalance(double minBalance) {
		this.minBalance = minBalance;
	}
    
}
