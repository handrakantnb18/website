package com.product.application.day14.product;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

// Find First Non-Empty String using Optional

public class FirstNonEmptyString {

	public static void main(String[] args) {
		
		 List<String> list = Arrays.asList("", " ", "Anil", "Seema");

	        String result = list.stream()
	                .filter(Objects::nonNull)
	                .filter(s -> !s.isBlank())
	                .findFirst()
	                .orElse("Not Found");

	        System.out.println(result);
	}
}
