package com.product.application.day15.product;

import java.util.concurrent.ConcurrentHashMap;

// ConcurrentHashMap does not lock the entire Map for every update

public class ConcurrentHashMapTwo {

	public static void main(String[] args) {

		ConcurrentHashMap<Integer, Integer> map = new ConcurrentHashMap<>();

		map.putIfAbsent(101, 1000);

		map.computeIfAbsent(102, key -> 2000);

		map.merge(101, 500, Integer::sum);

		System.out.println(map);

	}
}
