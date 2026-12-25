package com.product.application.day19.product;

import java.util.*;

// Find Square of Numbers using Streams

public class FindSequenceNum {

	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(2, 3, 4, 5);

		List<Integer> result = numbers.stream()
		        .map(n -> n * n)
		        .toList();

		System.out.println(result);
		
	}
}
