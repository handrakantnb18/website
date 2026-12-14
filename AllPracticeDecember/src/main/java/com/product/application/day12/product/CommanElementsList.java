package com.product.application.day12.product;

import java.util.*;

// Find Common Elements Between Two Lists

public class CommanElementsList {

	public static void main(String[] args) {
		
		List<Integer> list1 = List.of(10, 20, 30, 40);
		List<Integer> list2 = List.of(20, 40, 50, 60);

		List<Integer> result = list1.stream()
		        .filter(list2::contains)
		        .distinct()
		        .toList();

		System.out.println(result);
		
	}
}
