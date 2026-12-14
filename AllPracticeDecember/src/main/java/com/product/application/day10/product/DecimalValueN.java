package com.product.application.day10.product;

// Decimal to binary conversion can also be done without using arrays

public class DecimalValueN {

	static int decimalToBinary(int N) {

		int B_Number = 0;
		int cnt = 0;
		while (N != 0) {
			int rem = N % 2;
			double c = Math.pow(10, cnt);
			B_Number += rem * c;
			N /= 2;

			cnt++;
		}

		return B_Number;
	}

	public static void main(String[] args) {

		int N = 17;
		System.out.println("Decimal - " + N);

		System.out.print("Binary - ");
		System.out.println(decimalToBinary(N));

	}
}
