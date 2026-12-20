package com.product.application.day17.product;

import java.util.stream.IntStream;

// Check Palindrome String

public class CheckPaliondromString {

	public static void main(String[] args) {
		
		String str = "madam";

		boolean result = IntStream.range(0, str.length() / 2)
		        .allMatch(i -> str.charAt(i)
		                == str.charAt(str.length() - 1 - i));

		System.out.println(result);
		
	}
}
