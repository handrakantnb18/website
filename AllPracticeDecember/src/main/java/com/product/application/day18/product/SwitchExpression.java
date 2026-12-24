package com.product.application.day18.product;

// Switch Expression

public class SwitchExpression {

	public static void main(String[] args) {

		int day = 2;

		String result = switch (day) {
		case 1 -> "Monday";
		case 2 -> "Tuesday";
		case 3 -> "Wednesday";
		case 4 -> "Thursday";
		case 5 -> "Friday";
		case 6 -> "Saturday";
		
		default -> "Invalid Day";
		};

		System.out.println(result);

	}
}
