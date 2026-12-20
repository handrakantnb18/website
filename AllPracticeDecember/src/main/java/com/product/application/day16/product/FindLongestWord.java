package com.product.application.day16.product;

import java.util.Arrays;
import java.util.Comparator;

// Find Longest Word

public class FindLongestWord {

	public static void main(String[] args) {
		
		String str = "Java Spring Boot Microservices Developer";

		String result = Arrays.stream(str.split("\\s+"))
		        .max(Comparator.comparingInt(String::length))
		        .orElse(null);

		System.out.println(result);
		
	}
}
