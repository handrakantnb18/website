package com.product.application.day14.product;

// Create Banking Transaction using Record and Switch

record BankAccount(int accountNo, String name, double balance) {

}

public class BankingTransaction {

	public static void main(String[] args) {

		BankAccount account = new BankAccount(101, "Rahul", 50000);

		String type = "DEPOSIT";
		double amount = 10000;

		double newBalance = switch (type) {
		case "DEPOSIT" -> account.balance() + amount;
		case "WITHDRAW" -> account.balance() - amount;
		default -> account.balance();
		};

		System.out.println("Old Balance: " + account.balance());
		System.out.println("New Balance: " + newBalance);
		
	}
}
