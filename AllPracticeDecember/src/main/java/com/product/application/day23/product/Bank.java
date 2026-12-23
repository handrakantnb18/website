package com.product.application.day23.product;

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

	
	
	
}
