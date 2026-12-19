package com.product.application.day20.product;

import java.util.*;

// Find second-highest salary using Java 17

public class SecondHighestSalary {

	public static void main(String[] args) {

		List<Double> salaries = Arrays.asList
				(50000.0, 75000.0, 
						90000.0, 65000.0, 90000.0, 
						85000.0);

		double result = salaries.stream()
				.distinct()
				.sorted(Comparator.reverseOrder())
				.skip(1)
				.findFirst()
				.orElseThrow();

		System.out.println("Second Highest Salary: " + result);

	}
}
