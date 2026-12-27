package com.product.application.day27.product;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

// Find duplicate elements

public class FindDuplicatesNum {

	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(
	            10, 20, 30, 20, 40, 10, 50
	        );

	        Set<Integer> duplicates = numbers.stream()
	                .collect(Collectors.groupingBy(
	                    Function.identity(),
	                    Collectors.counting()
	                ))
	                .entrySet()
	                .stream()
	                .filter(e -> e.getValue() > 1)
	                .map(Map.Entry::getKey)
	                .collect(Collectors.toSet());

	        System.out.println(duplicates);
		
		
	}
}
