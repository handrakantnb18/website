package com.product.application.day22.product;

// Typecast integers or increment a char variable starting from 'A' to print letters sequentially

public class AlphabetTringle {

	public static void main(String[] args) {

		char letter = 'A';
		for (int r = 1; r <= 4; r++) {
			for (int c = 1; c <= r; c++) {
				System.out.print(letter + " ");
			}
			letter++;
			System.out.println();
		}

	}
}
