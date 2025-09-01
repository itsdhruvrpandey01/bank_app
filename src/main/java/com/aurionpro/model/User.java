package com.aurionpro.model;

public class User {
    private int id;
    private String name;
    private String email;
    private String aadharNo;
    private String address;
    private String passwordHash;
    private String customerId;
    private boolean isAdmin;
    private Long mobileNumber;
    
	public User(int id, String name,String customerId, String email, boolean isAdmin, String aadharNo, String address, String passwordHash,Long mobileNumber) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.aadharNo = aadharNo;
		this.address = address;
		this.passwordHash = passwordHash;
		this.customerId = customerId;
		this.isAdmin = isAdmin;
		this.mobileNumber = mobileNumber;
	}
	public Long getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(Long mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public User() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getAadharNo() {
		return aadharNo;
	}
	public void setAadharNo(String aadharNo) {
		this.aadharNo = aadharNo;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getPasswordHash() {
		return passwordHash;
	}
	public void setPasswordHash(String passwordHash) {
		this.passwordHash = passwordHash;
	}
	public boolean isAdmin() {
		return isAdmin;
	}
	public void setAdmin(boolean isAdmin) {
		this.isAdmin = isAdmin;
	}
}