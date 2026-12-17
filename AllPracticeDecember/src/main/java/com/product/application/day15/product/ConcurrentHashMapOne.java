package com.product.application.day15.product;

import java.util.concurrent.ConcurrentHashMap;

// ConcurrentHashMap Example with Multiple Threads

public class ConcurrentHashMapOne {

	public static void main(String[] args) {

		ConcurrentHashMap<Integer, String> map = new ConcurrentHashMap<>();

		Thread t1 = new Thread(() -> {
			map.put(101, "Rahul");
			map.put(102, "Amit");
		});

		Thread t2 = new Thread(() -> {
			map.put(103, "Sneha");
			map.put(104, "Priya");
		});

		Thread t3 = new Thread(() -> {
			map.put(105, "Vijay");
			map.put(106, "Neha");
		});

		t1.start();
		t2.start();
		t3.start();

		try {
			t1.join();
			t2.join();
			t3.join();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}

		System.out.println("ConcurrentHashMap: " + map);

	}
}
