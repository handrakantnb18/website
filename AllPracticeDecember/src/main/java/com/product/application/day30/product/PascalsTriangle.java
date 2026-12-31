package com.product.application.day30.product;

//  updating values iteratively rather than using helper factorial functions:

public class PascalsTriangle {

	public static void main(String[] args) {

		int n = 5;
		for (int i = 0; i < n; i++) {
			for (int space = 0; space < n - i; space++) {
				System.out.print(" ");
			}
			int number = 1;
			for (int j = 0; j <= i; j++) {
				System.out.print(number + " ");
				number = number * (i - j) / (j + 1);
			}
			System.out.println();
		}
	}
}
