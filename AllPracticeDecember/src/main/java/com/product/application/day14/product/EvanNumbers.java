package com.product.application.day14.product;

import java.util.Arrays;
import java.util.List;

// Find Even Numbers using Stream.toList()

public class EvanNumbers {

	public static void main(String[] args) {

		List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 
				12, 13, 14, 15, 16, 17, 18, 19, 20, 21,
				22, 23, 24, 25, 26, 27, 28, 29, 30);

		List<Integer> result = list.stream().filter(n -> n % 2 == 0).toList();

		System.out.println(result);

	}
}
