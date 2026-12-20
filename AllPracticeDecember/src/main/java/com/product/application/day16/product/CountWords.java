package com.product.application.day16.product;

import java.util.Arrays;

// Count Words in a String

public class CountWords {

	public static void main(String[] args) {
		
		String str = "Java Spring Boot Developer";

		long count = Arrays.stream(str.split("\\s+"))
				.count();

		System.out.println(count);
		
	}
}
