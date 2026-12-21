package com.product.application.day16.product;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//Find Numbers Starting with 1

public class FindNumberString {

	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(10, 15, 20, 100, 150, 250);

		List<Integer> result = numbers.stream()
		        .filter(n -> String.valueOf(n).startsWith("1"))
		        .collect(Collectors.toList());

		System.out.println(result);
		
	}
}
