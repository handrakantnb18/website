package com.product.application.day27.product;

import java.util.Optional;

// Handle null values using Optional

public class NullValueHandle {

	public static void main(String[] args) {

		String name = null;

		String result = 
				Optional.ofNullable(name)
				.map(String::toUpperCase)
				.orElse("Default Name");

		System.out.println(result);

	}
}
