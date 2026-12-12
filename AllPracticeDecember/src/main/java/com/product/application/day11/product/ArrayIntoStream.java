package com.product.application.day11.product;

import java.util.Arrays;

public class ArrayIntoStream {

	// Convert the array into a stream Use filter() to keep elements that are different from the key

	public static void main(String[] args) {
		
		Integer[] arr = { 3, 9, 2, 3, 1, 7, 2, 3, 5 };
		int key = 3;

		Integer[] result = Arrays.stream(arr)
				.filter(element -> element != key)
				.toArray(Integer[]::new);

		System.out.println(Arrays.toString(result));
		
	}
}
