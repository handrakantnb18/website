package com.product.application.day1.product;

import java.util.HashMap;

 // Write a Java program to count the frequency of each character in a string

public class CharacterFrequency {

	public static void main(String[] args) {
		
		HashMap<Character, Integer> map = new HashMap<>();

		String str = "chandrakant";
		
		for (char ch : str.toCharArray()) {

			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}

		System.out.println(map);
		
	}
}
