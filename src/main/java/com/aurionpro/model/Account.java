package com.aurionpro.model;

public class Account {
    private int id;
    private String accountNumber;
    private String ifcCode;
    private int userId;         // FK to User
    private String accountType; // savings or current
    private double balance;
    private boolean isActive;
	public Account(int id, String accountNumber, String ifcCode, int userId, String accountType,
			double balance,boolean isActive) {
		super();
		this.id = id;
		this.accountNumber = accountNumber;
		this.ifcCode = ifcCode;
		this.userId = userId;
		this.accountType = accountType;
		this.balance = balance;
		this.isActive = isActive;
	}
	public Account() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public String getIfcCode() {
		return ifcCode;
	}
	public void setIfcCode(String ifcCode) {
		this.ifcCode = ifcCode;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getAccountType() {
		return accountType;
	}
	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public boolean getIsActive() {
		return this.isActive;
	}
    public void setIsActive(boolean isActive) {
    	this.isActive = isActive;
    }
}
