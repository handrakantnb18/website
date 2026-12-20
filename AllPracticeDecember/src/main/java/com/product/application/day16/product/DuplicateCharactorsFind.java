package com.product.application.day16.product;

import java.util.*;
import java.util.stream.Collectors;

// Find Duplicate Characters

public class DuplicateCharactorsFind {

	public static void main(String[] args) {
		
		String str = "Chandrakant bhosale";

		Set<Character> result = str.chars()
		        .mapToObj(c -> (char) c)
		        .collect(Collectors.groupingBy(
		                c -> c, Collectors.counting()))
		        .entrySet()
		        .stream()
		        .filter(e -> e.getValue() > 1)
		        .map(Map.Entry::getKey)
		        .collect(Collectors.toSet());

		System.out.println(result);
		
	}
}
