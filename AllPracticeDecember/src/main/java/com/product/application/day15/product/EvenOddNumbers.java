package com.product.application.day15.product;

import java.util.*;
import java.util.stream.Collectors;

// Find Even and Odd Numbers

public class EvenOddNumbers {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(10, 15, 20, 25, 30, 35);

		List<Integer> even = list.stream()
		        .filter(n -> n % 2 == 0)
		        .collect(Collectors.toList());

		List<Integer> odd = list.stream()
		        .filter(n -> n % 2 != 0)
		        .collect(Collectors.toList());

		System.out.println("Even: " + even);
		System.out.println("Odd: " + odd);
		
	}
}
