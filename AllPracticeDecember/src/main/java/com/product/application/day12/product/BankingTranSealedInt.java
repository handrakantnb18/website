package com.product.application.day12.product;

// Banking Transaction using Sealed Interface and Pattern Matching

sealed interface Transaction permits Deposit, Withdraw {

}

record Deposit(double amount) implements Transaction {

}

record Withdraw(double amount) implements Transaction {

}

public class BankingTranSealedInt {

	public static void main(String[] args) {

		double balance = 50000;

		Transaction transaction = new Withdraw(10000);

		if (transaction instanceof Deposit d) {
			balance += d.amount();
		} else if (transaction instanceof Withdraw w) {
			balance -= w.amount();
		}

		System.out.println("Final Balance: " + balance);

	}
}
