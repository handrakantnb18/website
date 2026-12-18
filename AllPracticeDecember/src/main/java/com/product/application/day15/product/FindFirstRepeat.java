package com.product.application.day15.product;

// Find First Repeated Character

public class FindFirstRepeat {

	public static void main(String[] args) {
		
		String str = "Amitt";

		Character result = str.chars()
		        .mapToObj(c -> (char) c)
		        .filter(c -> str.indexOf(c) != str.lastIndexOf(c))
		        .findFirst()
		        .orElse(null);

		System.out.println(result);
		
	}
}
