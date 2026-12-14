package com.product.application.day10.product;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//Convert the array into a modifiable ArrayList he removeIf() method removes all elements

public class RemoveIfModifiableArrayList {

	public static void main(String[] args) {

		Integer[] arr = { 3, 9, 2, 3, 1, 7, 2, 3, 5 };
		Integer key = 3;

		List<Integer> list = new ArrayList<>(Arrays.asList(arr));

		list.removeIf(element -> element.equals(key));

		Integer[] result = list.toArray(new Integer[0]);

		System.out.println(Arrays.toString(result));

	}

}
