package com.product.application.day16.product;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

// Find Second Highest Number

public class FindSecondHigherNumber {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(10, 50, 30, 80, 80, 60);

		Integer result = list.stream()
		        .distinct()
		        .sorted(Comparator.reverseOrder())
		        .skip(1)
		        .findFirst()
		        .orElse(null);

		System.out.println(result);
		
	}
}
