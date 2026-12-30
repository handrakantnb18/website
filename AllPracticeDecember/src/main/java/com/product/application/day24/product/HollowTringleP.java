package com.product.application.day24.product;

// This prints a hollow equilateral triangle using stars with only the boundary

public class HollowTringleP {

	public static void printPattern(int n) {
		int i, j, k;

		for (i = 1; i <= n; i++) {

			for (j = i; j < n; j++) {
				System.out.print(" ");
			}

			for (k = 1; k <= (2 * i - 1); k++) {

				if (k == 1 || i == n || k == (2 * i - 1)) {
					System.out.print("*");
				}

				else {
					System.out.print(" ");
				}
			}

			System.out.println("");
		}
	}

	public static void main(String[] args) {

		int n = 7;

		printPattern(n);

	}
}
