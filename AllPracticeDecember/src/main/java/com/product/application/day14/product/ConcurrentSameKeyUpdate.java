package com.product.application.day14.product;

import java.util.concurrent.ConcurrentHashMap;

// When two threads try to update the same key in a ConcurrentHashMap

public class ConcurrentSameKeyUpdate {

	public static void main(String[] args) throws InterruptedException {

		ConcurrentHashMap<Integer, String> map = new ConcurrentHashMap<>();

		map.put(101, "Rahul");

		Thread t1 = new Thread(() -> {
			map.put(101, "Amit");
			System.out.println("Thread 1 updated key 101");
		});

		Thread t2 = new Thread(() -> {
			map.put(101, "Sneha");
			System.out.println("Thread 2 updated key 101");
		});

		t1.start();
		t2.start();

		t1.join();
		t2.join();

		System.out.println("Final Value: " + map.get(101));
	}
}
