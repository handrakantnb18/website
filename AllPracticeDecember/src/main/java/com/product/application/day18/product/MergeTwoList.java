package com.product.application.day18.product;

import java.util.*;
import java.util.stream.Stream;

// Merge Two Lists and Remove Duplicates

public class MergeTwoList {

	public static void main(String[] args) {
		
		List<Integer> list1 = Arrays.asList(10, 20, 30);
		List<Integer> list2 = Arrays.asList(30, 40, 50);

		List<Integer> result = Stream.concat(
		        list1.stream(), list2.stream())
		        .distinct()
		        .toList();

		System.out.println(result);
		
	}
}
