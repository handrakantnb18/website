package com.product.application.day31.product;

// Bank class – Common model

public class Bank {

	private Integer id;

	private String name;

	private Double balance;

	private String branch;

	private String city;

	private String accountType;

	private String email;

	private String ifsc;

	public Bank(Integer id, String name, Double balance, String branch, String city, String accountType, String email,
			String ifsc) {
		super();
		this.id = id;
		this.name = name;
		this.balance = balance;
		this.branch = branch;
		this.city = city;
		this.accountType = accountType;
		this.email = email;
		this.ifsc = ifsc;
	}
	
	
	
	
}
