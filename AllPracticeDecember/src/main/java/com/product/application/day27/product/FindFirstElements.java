package com.product.application.day27.product;

import java.util.*;

// Find the first element using Optional

public class FindFirstElements {

	public static void main(String[] args) {
		
		 List<String> names = Arrays.asList(
		            "Rahul", "Amit", "Sneha", "Priya"
		        );

		        Optional<String> result = names.stream()
		                .filter(name -> name.startsWith("S"))
		                .findFirst();

		        System.out.println(result.orElse("Name Not Found"));
	}
}
