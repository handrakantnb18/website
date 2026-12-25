package com.product.application.day19.product;

import java.util.*;

// Find First Non-Empty String using Optional

public class FindFirstNonEmpty {

	public static void main(String[] args) {
		
		List<String> names = Arrays.asList(
		        "", " ", "Java", "Spring");

		String result = names.stream()
		        .filter(Objects::nonNull)
		        .filter(s -> !s.trim().isEmpty())
		        .findFirst()
		        .orElse("Not Found");

		System.out.println(result);
		
	}
}
