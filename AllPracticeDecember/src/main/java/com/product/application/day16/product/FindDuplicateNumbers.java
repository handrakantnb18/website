package com.product.application.day16.product;

import java.util.*;
import java.util.stream.Collectors;

// Find Duplicate Numbers

public class FindDuplicateNumbers {

	public static void main(String[] args) {

		List<Integer> list = Arrays.asList
				(10, 20, 30, 20, 40, 10);

		Set<Integer> result = list.stream()
				.filter(n -> Collections.frequency
						(list, n) > 1)
				.collect(Collectors.toSet());

		System.out.println(result);

	}
}
