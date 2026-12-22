package com.product.application.day17.product;

import java.util.*;
import java.util.stream.Collectors;

// Find Numbers Starting with 1

public class FindNumberString {

	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(10, 5, 15, 20, 100, 150, 250);

		List<Integer> result = numbers.stream()
		        .filter(n -> String.valueOf(n).startsWith("1"))
		        .collect(Collectors.toList());

		System.out.println(result);
		
	}
}
