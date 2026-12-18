package com.product.application.day15.product;

import java.util.Arrays;
import java.util.List;

// Find Average of Numbers

public class FindAverageNumber {

	public static void main(String[] args) {

		List<Integer> list = Arrays.asList
				(10, 15, 20, 95, 55, 25, 30, 35);

		double avg = list.stream()
				.mapToInt(Integer::intValue)
				.average()
				.orElse(0);

		System.out.println(avg);

	}
}
