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

	// Bank class – Common model -- We will use these 8 variables in our Bank class

	@Override
	public String toString() {
		return "Bank [id=" + id + ", name=" + name + ", balance=" + balance + ", branch=" + branch + ", city=" + city
				+ ", accountType=" + accountType + ", email=" + email + ", ifsc=" + ifsc + "]";
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getIfsc() {
		return ifsc;
	}

	public void setIfsc(String ifsc) {
		this.ifsc = ifsc;
	}
	
	
	
}
