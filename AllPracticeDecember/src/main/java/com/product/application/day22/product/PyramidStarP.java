package com.product.application.day22.product;

// To center the pyramid, use one inner loop to print leading spaces and a second inner loop

public class PyramidStarP {

	public static void main(String[] args) {

		int n = 4;

		for (int r = 1; r <= n; r++) {
			for (int s = n - r; s > 0; s--)
				System.out.print(" ");
			for (int c = 1; c <= 2 * r - 1; c++)
				System.out.print("*");
			System.out.println();
		}

	}
}
