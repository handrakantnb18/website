package com.product.application.day19.product;

// Banking Application using Record and Switch Expression

record BankAccount(int accountNo, String name, double balance) {
	
	
}

public class BankingAppliRecord {

	public static void main(String[] args) {
		
		  BankAccount account =
	                new BankAccount(101, "Rahul", 50000);

	        String transaction = "DEPOSIT";
	        double amount = 10000;

	        double newBalance = switch (transaction) {

	            case "DEPOSIT" -> account.balance() + amount;

	            case "WITHDRAW" -> account.balance() - amount;

	            default -> account.balance();
	        };

	        System.out.println("Account Holder: " + account.name());
	        System.out.println("Old Balance: " + account.balance());
	        System.out.println("New Balance: " + newBalance);
	        
	}
}
