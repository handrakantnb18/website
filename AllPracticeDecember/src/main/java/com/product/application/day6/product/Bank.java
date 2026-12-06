package com.product.application.day6.product;

public class Bank {

	private Integer bid;
	
	private String bankName;
	
	private String branch;
	
	private String ifscCode;
	
	private String accountHolderName;
	
	private Long accountNumber;
	
	private String accountType;
	
	private Double balance;
	
	private String city;
	
	private String state;

	
	@Override
	public String toString() {
		return "Bank [bid=" + bid + ", bankName=" + bankName + ", branch=" + branch + ", ifscCode=" + ifscCode
				+ ", accountHolderName=" + accountHolderName + ", accountNumber=" + accountNumber + ", accountType="
				+ accountType + ", balance=" + balance + ", city=" + city + ", state=" + state + "]";
	}


	public Integer getBid() {
		return bid;
	}


	public void setBid(Integer bid) {
		this.bid = bid;
	}


	public String getBankName() {
		return bankName;
	}


	public void setBankName(String bankName) {
		this.bankName = bankName;
	}


	public String getBranch() {
		return branch;
	}


	public void setBranch(String branch) {
		this.branch = branch;
	}


	public String getIfscCode() {
		return ifscCode;
	}


	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}


	public String getAccountHolderName() {
		return accountHolderName;
	}


	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}


	public Long getAccountNumber() {
		return accountNumber;
	}


	public void setAccountNumber(Long accountNumber) {
		this.accountNumber = accountNumber;
	}


	public String getAccountType() {
		return accountType;
	}


	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}


	public Double getBalance() {
		return balance;
	}


	public void setBalance(Double balance) {
		this.balance = balance;
	}


	public String getCity() {
		return city;
	}


	public void setCity(String city) {
		this.city = city;
	}


	public String getState() {
		return state;
	}


	public void setState(String state) {
		this.state = state;
	}


	public Bank(Integer bid, String bankName, String branch, String ifscCode, String accountHolderName,
			Long accountNumber, String accountType, Double balance, String city, String state) {
		super();
		this.bid = bid;
		this.bankName = bankName;
		this.branch = branch;
		this.ifscCode = ifscCode;
		this.accountHolderName = accountHolderName;
		this.accountNumber = accountNumber;
		this.accountType = accountType;
		this.balance = balance;
		this.city = city;
		this.state = state;
	}
	
	
	

}
