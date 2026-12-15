package com.product.application.day12.product;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

// Remove Null Values using Stream

public class RemoveNullString {

	public static void main(String[] args) {
		
		List<String> list = Arrays.asList
				("Amit", null, "Pooja", null, "Shiv");

		List<String> result = list.stream()
				.filter(Objects::nonNull)
				.toList();

		System.out.println(result);
		
	}
}
