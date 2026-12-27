package com.product.application.day27.product;

//A Bank class can contain 10 variables

public class Bank {

	private Integer bid;

	private String bankName;

	private String accountHolderName;

	private String email;

	private Double balance;

	private String branch;

	private String city;

	private String accountType;

	private Long accountNumber;

	private String ifscCode;

	@Override
	public String toString() {
		return "Bank [bid=" + bid + ", bankName=" + bankName + ", accountHolderName=" + accountHolderName + ", email="
				+ email + ", balance=" + balance + ", branch=" + branch + ", city=" + city + ", accountType="
				+ accountType + ", accountNumber=" + accountNumber + ", ifscCode=" + ifscCode + "]";
	}
	
	// 10 variables to store Bank information such as ID, name, email, marks, course, and city.

	public Bank(Integer bid, String bankName, String accountHolderName, String email, Double balance, String branch,
			String city, String accountType, Long accountNumber, String ifscCode) {
		super();
		this.bid = bid;
		this.bankName = bankName;
		this.accountHolderName = accountHolderName;
		this.email = email;
		this.balance = balance;
		this.branch = branch;
		this.city = city;
		this.accountType = accountType;
		this.accountNumber = accountNumber;
		this.ifscCode = ifscCode;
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

	public String getAccountHolderName() {
		return accountHolderName;
	}

	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Double getBalance() {
		return balance;
	}

	public void setBalance(Double balance) {
		this.balance = balance;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public Long getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(Long accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	
	
	
	
}
