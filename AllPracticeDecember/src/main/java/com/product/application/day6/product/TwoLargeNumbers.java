package com.product.application.day6.product;

import java.math.BigInteger;

// Add Two Large Numbers Using BigInteger

public class TwoLargeNumbers {

	public static void main(String[] args) {

		BigInteger sum;
		String input1 = "9482423949832423492342323546";
		String input2 = "6484464684864864864864876543";
		
		BigInteger a = new BigInteger(input1);
		BigInteger b = new BigInteger(input2);
		
		sum = a.add(b);
		System.out.println("Sum of Two BigIntegers: " + sum);

	}
}
