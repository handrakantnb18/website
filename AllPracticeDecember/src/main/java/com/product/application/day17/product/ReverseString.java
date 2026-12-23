package com.product.application.day17.product;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

// Reverse a String using Java 8

public class ReverseString {

	public static void main(String[] args) {

		String str = "Bhosale Chandrakant";

		String result = IntStream.range
				(0, str.length())
				.mapToObj(i -> String.valueOf
						(str.charAt
								(str.length() - 1 - i)))
				.collect(Collectors.joining());

		System.out.println(result);

	}
}
