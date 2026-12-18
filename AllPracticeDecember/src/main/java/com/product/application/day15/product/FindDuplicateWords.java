package com.product.application.day15.product;

import java.util.*;
import java.util.stream.Collectors;

// Find Duplicate Words

public class FindDuplicateWords {

	public static void main(String[] args) {
		
		String str = "java spring java boot spring java";

		Set<String> result = Arrays.stream(str.split("\\s+"))
		        .collect(Collectors.groupingBy(
		                s -> s, Collectors.counting()))
		        .entrySet()
		        .stream()
		        .filter(e -> e.getValue() > 1)
		        .map(Map.Entry::getKey)
		        .collect(Collectors.toSet());

		System.out.println(result);
		
	}
}
