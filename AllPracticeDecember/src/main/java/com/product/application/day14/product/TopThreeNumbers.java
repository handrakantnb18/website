package com.product.application.day14.product;

import java.util.*;

// Find Top 3 Highest Numbers

public class TopThreeNumbers {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList
				(95, 10, 80, 30, 20, 90, 70, 50);

		List<Integer> result = list.stream()
		        .sorted(Comparator.reverseOrder())
		        .limit(3)
		        .toList();

		System.out.println(result);
		
	}
}
