package com.product.application.day22.product;

//  separate counter variable outside the loops and increment it each time a value

public class SequentialNumbers {

	public static void main(String[] args) {

		int count = 1, maxRows = 4;
		
		for (int r = 1; r <= maxRows; r++) {
			for (int c = 1; c <= r; c++) {
				System.out.print(count++ + " ");
			}
			System.out.println();
		}

	}
}
