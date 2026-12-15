package com.product.application.day14.product;

import java.util.*;

import java.util.stream.Collectors;

// Find Duplicate Numbers

public class DuplicateNumber {

	public static void main(String[] args) {
		
		 List<Integer> list = Arrays.asList(
	               5, 10, 20, 30, 5, 25, 20, 40, 10, 50, 25);

	        Set<Integer> result = list.stream()
	                .collect(Collectors.groupingBy(
	                        n -> n, Collectors.counting()))
	                .entrySet()
	                .stream()
	                .filter(e -> e.getValue() > 1)
	                .map(Map.Entry::getKey)
	                .collect(Collectors.toSet());

	        System.out.println(result);
	        
	}
}
