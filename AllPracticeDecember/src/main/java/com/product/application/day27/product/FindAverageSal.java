package com.product.application.day27.product;

import java.util.*;

// 4. Find the average salary

public class FindAverageSal {

	public static void main(String[] args) {

		List<Integer> salaries = Arrays.asList
				(30000, 50000, 70000, 90000);

		double average = salaries.stream()
				.mapToInt(Integer::intValue)
				.average()
				.orElse(0.0);

		System.out.println("Average Salary: " + average);

	}
}
