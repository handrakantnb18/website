package com.product.application.day29.product;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

//Remove Null Values using Stream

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
