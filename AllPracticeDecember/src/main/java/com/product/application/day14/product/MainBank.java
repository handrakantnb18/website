package com.product.application.day14.product;

// Create Sealed Class

sealed class BankTwo permits SBI, HDFC {

}

final class SBI extends BankTwo {

}

final class HDFC extends BankTwo {

}

public class MainBank {

	public static void main(String[] args) {

		BankTwo bank = new SBI();

		System.out.println(bank.getClass().getSimpleName());

		BankTwo bank1 = new HDFC();

		System.out.println(bank1.getClass().getSimpleName());

	}

}
