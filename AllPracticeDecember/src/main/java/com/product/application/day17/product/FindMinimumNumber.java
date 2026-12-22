package com.product.application.day17.product;

import java.util.*;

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
