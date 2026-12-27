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

	
	
}
