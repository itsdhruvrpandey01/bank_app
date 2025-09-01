package com.aurionpro.model;

public class CurrentAccount {
	private int id;
    private int accountId;         // FK to Account
    private double overdraftLimit;
	public CurrentAccount(int id, int accountId, double overdraftLimit) {
		super();
		this.id = id;
		this.accountId = accountId;
		this.overdraftLimit = overdraftLimit;
	}
	public CurrentAccount() {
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
	public double getOverdraftLimit() {
		return overdraftLimit;
	}
	public void setOverdraftLimit(double overdraftLimit) {
		this.overdraftLimit = overdraftLimit;
	}
	
}
