package com.product.application.day6.product;

import java.math.BigInteger;

// how BigInteger class works in Java, It allows us to calculate factorials of very large number

public class BigIntegerNumbers {

	public static BigInteger factorial(int n) {
		BigInteger res = BigInteger.ONE;
		for (int i = 2; i <= n; i++) {
			res = res.multiply(BigInteger.valueOf(i));
		}
		return res;
	}

	public static void main(String[] args) {

		int num = 100;
		
		System.out.println("Factorial of " + num + " is " + factorial(num));

	}
}
