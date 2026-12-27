package com.product.application.day27.product;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

// Find the highest salary using Streams

public class CompareNumbers {

	public static void main(String[] args) {

		List<Integer> salaries = Arrays.asList
				(30000, 50000, 70000, 90000, 60000);

		Optional<Integer> highestSalary = 
				salaries.stream()
				.max(Integer::compareTo);

		System.out.println("Highest Salary: " 
		+ highestSalary.get());

	}
}
