package com.product.application.day15.product;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

// Count Character Frequency

public class CountCharactorFreq {

	public static void main(String[] args) {
		
		String str = "programming";

		Map<Character, Long> map = str.chars()
		        .mapToObj(c -> (char) c)
		        .collect(Collectors.groupingBy(
		                c -> c, LinkedHashMap::new,
		                Collectors.counting()));

		System.out.println(map);
		
	}
}
