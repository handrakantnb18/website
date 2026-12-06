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
	
	

}
