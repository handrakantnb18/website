package com.product.application.day16.product;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// Sort Numbers Ascending

public class SortNumberAscending {

	public static void main(String[] args) {

		List<Integer> list = Arrays.asList(10, 15, 20, 25, 30, 35);

		List<Integer> result = list.stream()
				.sorted()
				.collect(Collectors.toList());

		System.out.println(result);

	}
}
