package com.product.application.day15.product;

import java.util.*;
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
