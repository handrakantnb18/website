package com.product.application.day14.product;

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
