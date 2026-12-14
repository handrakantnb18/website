package com.product.application.day10.product;

// Traverse the string while the current character is '0'.

public class TraverseTheString {

	static String removeLeadingZeros(String str) {

		int index = 0;

		while (index < str.length() && str.charAt(index) == '0') {
			index++;
		}

		if (index == str.length()) {
			return "0";
		}

		return str.substring(index);
	}

	public static void main(String[] args) {

		String str = "00000123569";

		System.out.println("Original String: " + str);
		System.out.println("String after removing leading zeros: " + removeLeadingZeros(str));

	}
}
