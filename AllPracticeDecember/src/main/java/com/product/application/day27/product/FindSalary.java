package com.product.application.day27.product;

import java.util.*;

// Find salaries greater than 50,000

public class FindSalary {

	public static void main(String[] args) {

		List<Integer> salaries = 
				Arrays.asList(30000, 50000, 70000, 90000, 60000);

		salaries.stream()
		.filter(s -> s > 50000)
		.forEach(System.out::println);

	}
}
