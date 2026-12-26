package com.product.application.day22.product;

// Prints a right-angled triangle with numbers in increasing row order

public class NumberTringlePattern {

	public static void printPattern(int n) {
		int i, j;

		for (i = 1; i <= n; i++) {

			for (j = 1; j <= n - i; j++) {
				System.out.print(" ");
			}

			for (j = 1; j <= i; j++) {
				System.out.print(i + " ");
			}

			System.out.println();
		}
	}

	public static void main(String[] args) {

		int n = 6;

		printPattern(n);

	}
}
