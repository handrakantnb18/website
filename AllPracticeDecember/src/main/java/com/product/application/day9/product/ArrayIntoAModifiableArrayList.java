package com.product.application.day9.product;

import java.util.*;

// Convert the array into a modifiable ArrayList Use removeAll() to remove every occurrence

public class ArrayIntoAModifiableArrayList {

	public static void main(String[] args) {

		Integer[] arr = { 3, 9, 2, 3, 1, 7, 2, 3, 5 };
		Integer key = 3;

		List<Integer> list = new ArrayList<>
		(Arrays.asList(arr));

		list.removeAll(Arrays.asList(key));

		Integer[] result = list.toArray(new Integer[0]);

		System.out.println(Arrays.toString(result));

	}
}

