package com.product.application.day16.product;

import java.util.Arrays;
import java.util.List;

public class FindMinimumNumber {

	public static void main(String[] args) {

		List<Integer> list = Arrays.asList
				(25, 10, 50, 35, 30, 80, 60, 90);
		
		Integer min = list.stream()
				.min(Integer::compareTo)
				.orElse(null);

		System.out.println(min);

	}
}
