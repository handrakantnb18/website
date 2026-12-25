package com.product.application.day19.product;

import java.util.*;
import java.util.stream.Collectors;

// Find Duplicate Elements

public class FindDuplicate {

	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(
		        10, 20, 30, 20, 40, 10, 50);

		Set<Integer> result = numbers.stream()
		        .filter(n -> Collections.frequency(numbers, n) > 1)
		        .collect(Collectors.toSet());

		System.out.println(result);
		
	}
}
