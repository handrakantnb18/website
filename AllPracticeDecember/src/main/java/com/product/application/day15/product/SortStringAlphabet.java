package com.product.application.day15.product;

import java.util.*;
import java.util.stream.Collectors;

// Sort Strings Alphabetically

public class SortStringAlphabet {

	public static void main(String[] args) {
		
		List<String> names = Arrays.asList(
		        "Rahul", "Amit", "Vijay", "Chandrakant");

		List<String> result = names.stream()
		        .sorted()
		        .collect(Collectors.toList());

		System.out.println(result);
		
	}
}
