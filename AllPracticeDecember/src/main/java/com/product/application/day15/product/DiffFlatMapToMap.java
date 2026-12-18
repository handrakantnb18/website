package com.product.application.day15.product;

import java.util.*;
import java.util.stream.Collectors;

// flatMap(): Converts each input element into a Stream and flattens multiple Streams into one Stream.

public class DiffFlatMapToMap {

	public static void main(String[] args) {

		List<List<Integer>> numbers = Arrays.asList(
				Arrays.asList(10, 20), 
				Arrays.asList(30, 40),
				Arrays.asList(50, 60),
				Arrays.asList(70, 80),
				Arrays.asList(90, 100));

		List<Integer> result = numbers.stream()
				.flatMap(List::stream)
				.collect(Collectors.toList());

		System.out.println(result);

	}
}
