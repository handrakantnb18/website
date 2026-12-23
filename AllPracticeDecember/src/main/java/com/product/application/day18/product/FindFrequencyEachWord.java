package com.product.application.day18.product;

import java.util.*;
import java.util.stream.Collectors;

// Find Frequency of Each Word

public class FindFrequencyEachWord {

	public static void main(String[] args) {
		
		String str = "java spring java boot spring java";

		Map<String, Long> result = Arrays.stream(str.split("\\s+"))
		        .collect(Collectors.groupingBy(
		                s -> s,
		                Collectors.counting()
		        ));

		System.out.println(result);
		
	}
}
