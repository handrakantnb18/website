package com.product.application.day14.product;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

// Remove Null Values using Stream

public class RemoveNull {

	public static void main(String[] args) {

		List<String> list = Arrays.asList
				("Java", null, "Spring", null, "AWS");

		List<String> result = list.stream()
				.filter(Objects::nonNull)
				.toList();

		System.out.println(result);

	}
}
