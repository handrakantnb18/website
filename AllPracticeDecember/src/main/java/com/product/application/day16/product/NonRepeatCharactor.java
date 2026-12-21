package com.product.application.day16.product;

// Find First Non-Repeated Character

public class NonRepeatCharactor {

	public static void main(String[] args) {
		
		String str = "RamaR";

		Character result = str.chars()
		        .mapToObj(c -> (char) c)
		        .filter(c -> str.indexOf(c) == str.lastIndexOf(c))
		        .findFirst()
		        .orElse(null);

		System.out.println(result);
		
	}
}
