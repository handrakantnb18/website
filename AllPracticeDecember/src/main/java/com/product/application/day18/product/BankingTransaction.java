package com.product.application.day18.product;

// Banking Application using Sealed Classes and Records

sealed interface Transaction
permits Deposit, Withdraw {
	
}

record Deposit(double amount) implements Transaction {
}

record Withdraw(double amount) implements Transaction {
}


public class BankingTransaction {

	public static void main(String[] args) {
		
		 double balance = 50000;

	        Transaction transaction = new Deposit(10000);

	        if (transaction instanceof Deposit d) {
	            balance += d.amount();
	        } else if (transaction instanceof Withdraw w) {
	            balance -= w.amount();
	        }

	        System.out.println("Final Balance: " + balance);
	        
	}
}
