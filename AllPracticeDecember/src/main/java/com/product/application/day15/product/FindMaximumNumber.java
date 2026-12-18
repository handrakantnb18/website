package com.product.application.day15.product;

import java.util.*;

// Find Maximum Number

public class FindMaximumNumber {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(10, 50, 30, 80, 60);

		Integer max = list.stream()
		        .max(Integer::compareTo)
		        .orElse(null);

		System.out.println(max);
		
	}
}
