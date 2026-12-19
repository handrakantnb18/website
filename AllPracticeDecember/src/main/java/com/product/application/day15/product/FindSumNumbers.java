package com.product.application.day15.product;

import java.util.*;

// Find Sum of Numbers

public class FindSumNumbers {

	public static void main(String[] args) {

		List<Integer> list = Arrays.asList
				(10, 15, 20, 25, 30, 35);

		int sum = list.stream()
				.mapToInt(Integer::intValue)
				.sum();

		System.out.println(sum);

	}
}
