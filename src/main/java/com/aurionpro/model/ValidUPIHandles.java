package com.aurionpro.model;

public class ValidUPIHandles {
	private int id;
	private String handleSuffix;
	private String providerName;
	private boolean isActive;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getHandleSuffix() {
		return handleSuffix;
	}
	public void setHandleSuffix(String handleSuffix) {
		this.handleSuffix = handleSuffix;
	}
	public String getProviderName() {
		return providerName;
	}
	public void setProviderName(String providerName) {
		this.providerName = providerName;
	}
	public boolean isActive() {
		return isActive;
	}
	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}
	public ValidUPIHandles(int id, String handleSuffix, String providerName, boolean isActive) {
		super();
		this.id = id;
		this.handleSuffix = handleSuffix;
		this.providerName = providerName;
		this.isActive = isActive;
	}
	public ValidUPIHandles() {
		super();
		// TODO Auto-generated constructor stub
	}
}
