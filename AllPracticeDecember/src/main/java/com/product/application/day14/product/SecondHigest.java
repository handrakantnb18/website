package com.product.application.day14.product;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

// Find Second Highest Number

public class SecondHigest {

	public static void main(String[] args) {

		List<Integer> list = Arrays.asList
				(5, 10, 25, 50, 35, 30, 88, 80, 90, 60, 80);

		Integer result = list.stream()
				.distinct()
				.sorted(Comparator.reverseOrder())
				.skip(1)
				.findFirst()
				.orElse(null);

		System.out.println(result);

	}
}
