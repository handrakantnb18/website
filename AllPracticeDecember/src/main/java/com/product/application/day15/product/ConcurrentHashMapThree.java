package com.product.application.day15.product;

import java.util.concurrent.ConcurrentHashMap;

// Real-Time Banking Application Suppose multiple customers are accessing banking account information simultaneously

public class ConcurrentHashMapThree {

	public static void main(String[] args) {

		ConcurrentHashMap<Integer, Double> accounts = new ConcurrentHashMap<>();

		accounts.put(101, 50000.0);
		accounts.put(102, 75000.0);
		accounts.put(103, 90000.0);

		Double balance = accounts.get(101);

		accounts.computeIfPresent(101, (key, oldBalance) -> oldBalance - 5000);

		System.out.println(accounts.get(101));
		System.out.println(accounts.get(102));
		System.out.println(accounts.get(103));

	}
}
