package com.product.application.day15.product;

import java.util.*;
import java.util.stream.Collectors;

// map(): Converts each input element into one output element.

public class DiffMapToFlatMap {

	public static void main(String[] args) {

		List<String> names = Arrays.asList
				("Rahul", "Amit", "Sneha", "Priya");

		List<Integer> result = names.stream()
				.map(String::length)
				.collect(Collectors.toList());

		System.out.println(result);

	}
}
