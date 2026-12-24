package com.product.application.day18.product;

import java.util.*;

// Remove Null Values using Stream

public class RemoveNullNums {

	public static void main(String[] args) {
		
		List<String> names = Arrays.asList(
		        "Rahul", null, "Amit", null, "Sneha");

		List<String> result = names.stream()
		        .filter(Objects::nonNull)
		        .toList();

		System.out.println(result);
		
	}
}
