package com.product.application.day8.product;

// Prints an inverted and then upright right half pyramid (like K shaped), forming a symmetrical star pattern

public class KPattern {

	public static void printPattern(int n) {
		int i, j;

		for (i = n; i >= 1; i--) {

			for (j = 1; j <= i; j++) {
				System.out.print("*");
			}

			System.out.println();
		}

		for (i = 2; i <= n; i++) {

			for (j = 1; j <= i; j++) {
				System.out.print("*");
			}

			System.out.println();
		}
	}

	public static void main(String[] args) {

		int n = 6;

		printPattern(n);
	}
}
