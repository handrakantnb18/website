package com.product.application.day27.product;

import java.util.*;

// Find the second-highest salary

public class SecondHiegestNum {

	public static void main(String[] args) {

		List<Integer> salaries = Arrays.asList
				(30000, 50000, 70000, 90000, 60000, 90000);

		Optional<Integer> secondHighest = 
				salaries.stream()
				.distinct()
				.sorted(Comparator.reverseOrder())
				.skip(1)
				.findFirst();

		System.out.println("Second Highest: " + secondHighest.orElse(0));

	}
}
