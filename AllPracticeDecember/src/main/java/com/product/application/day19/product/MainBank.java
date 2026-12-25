package com.product.application.day19.product;

// Create Sealed Class

sealed class Bank permits SBI, HDFC {

}

final class SBI extends Bank {

}

final class HDFC extends Bank {

}

public class MainBank {

	public static void main(String[] args) {

		Bank bank = new SBI();

		System.out.println(bank.getClass().getSimpleName());

		Bank bank1 = new HDFC();

		System.out.println(bank1.getClass().getSimpleName());

		
	}
}
