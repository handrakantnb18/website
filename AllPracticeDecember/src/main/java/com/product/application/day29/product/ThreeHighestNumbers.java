package com.product.application.day29.product;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

// Find Top 3 Highest Numbers

public class ThreeHighestNumbers {

	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(10, 50, 80, 30, 90, 70);

		List<Integer> result = numbers.stream()
		        .sorted(Comparator.reverseOrder())
		        .limit(3)
		        .collect(Collectors.toList());

		System.out.println(result);

	}
}
