package com.product.application.day14.product;

// Pattern Matching using instanceof

public class PatternMaching {

	public static void main(String[] args) {
		
		Object obj = "Chandrakant Bhosale";

        if (obj instanceof String str) {
            System.out.println(str.toUpperCase());
        }
	}
} 
