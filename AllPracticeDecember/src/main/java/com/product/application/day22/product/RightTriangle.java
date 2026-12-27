package com.product.application.day22.product;

// This basic pattern prints an increasing number of stars on each line

public class RightTriangle {

	public static void main(String[] args) {

		int rows = 5;
		for (int i = 1; i <= rows; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}

	}
}
