package com.product.application.day9.product;

// The do-while loop executes at least once for every row. It first prints the upper pyramid 

public class DoWhileLoop {

	public static void main(String[] args) {

		int number = 7;

		int m, n;

		for (m = 1; m <= number; m++) {

			for (n = 1; n <= number - m; n++) {
				System.out.print(" ");
			}

			for (n = 1; n <= m * 2 - 1; n++) {
				System.out.print("*");
			}

			System.out.println();
		}

		for (m = number - 1; m > 0; m--) {

			for (n = 1; n <= number - m; n++) {
				System.out.print(" ");
			}

			for (n = 1; n <= m * 2 - 1; n++) {
				System.out.print("*");
			}

			System.out.println();
		}

	}
}
