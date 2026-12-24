package com.product.application.day18.product;

// Pattern Matching for instanceof

public class PatternMatching {

	public static void main(String[] args) {

		Object obj = "Java Developer";

		if (obj instanceof String str) {
			System.out.println(str.toUpperCase());
		}

	}
}
