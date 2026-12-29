package com.product.application.day23.product;

// This creates a right-angled triangle aligned to the left using stars

public class RightHalfPyramidPat {

	public static void printPattern(int n) {
		int i, j;

		for (i = 1; i <= n; i++) {

			for (j = 1; j <= i; j++) {
				System.out.print("*");
			}

			System.out.println();
		}
	}

	public static void main(String[] args) {

		int n = 9;

		printPattern(n);

	}
}
