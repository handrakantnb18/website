package com.product.application.day14.product;

// Switch Expression

public class MainSwitch {

	public static void main(String[] args) {

		int day = 4;

		String result = switch (day) {
		case 1 -> "Monday";
		case 2 -> "Tuesday";
		case 3 -> "Wednesday";
		case 4 -> "Thursday";
		case 5 -> "Friday";
		case 6 -> "Saturday";

		default -> "Invalid";
		};

		System.out.println(result);

	}
}
