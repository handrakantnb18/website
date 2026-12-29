package com.product.application.day24.product;

// Prints a symmetrical hollow diamond made of stars, with spaces in the middle and stars only at the borders

public class HollowDiamondPy {

	public static void printPattern(int n) {
		int i, j;

		for (i = 1; i <= n; i++) {

			for (j = 1; j <= n - i; j++) {
				System.out.print(" ");
			}

			for (j = 1; j <= 2 * i - 1; j++) {
				if (j == 1 || j == 2 * i - 1)
					System.out.print("*");
				else
					System.out.print(" ");
			}
			System.out.println();
		}

		for (i = n - 1; i >= 1; i--) {

			for (j = 1; j <= n - i; j++) {
				System.out.print(" ");
			}

			for (j = 1; j <= 2 * i - 1; j++) {
				if (j == 1 || j == 2 * i - 1)
					System.out.print("*");
				else
					System.out.print(" ");
			}
			System.out.println();
		}
	}

	public static void main(String[] args) {

		int n = 7;

		printPattern(n);
	}
}
