package com.product.application.day6.product;

import java.util.*;
import java.util.stream.Collectors;

public class BankMap {

	public static void main(String[] args) {

		Map<Integer, Bank> map = new HashMap<>();

		map.put(101, new Bank(101, "SBI", "Pune", "SBIN0001234", "Rahul", 12345678901L, "Savings", 50000.0, "Pune",
				"Maharashtra"));

		map.put(102, new Bank(102, "HDFC", "Mumbai", "HDFC0001234", "Amit", 12345678902L, "Current", 75000.0, "Mumbai",
				"Maharashtra"));

		map.put(103, new Bank(103, "ICICI", "Sangli", "ICIC0001234", "Sneha", 12345678903L, "Savings", 65000.0,
				"Sangli", "Maharashtra"));

		map.put(104, new Bank(104, "Axis", "Pune", "UTIB0001234", "Priya", 12345678904L, "Salary", 85000.0, "Pune",
				"Maharashtra"));

		map.put(105, new Bank(105, "Kotak", "Kolhapur", "KKBK0001234", "Vijay", 12345678905L, "Savings", 40000.0,
				"Kolhapur", "Maharashtra"));

		map.put(106, new Bank(106, "BOB", "Nashik", "BARB0001234", "Neha", 12345678906L, "Current", 95000.0, "Nashik",
				"Maharashtra"));

		map.put(107, new Bank(107, "PNB", "Mumbai", "PUNB0001234", "Kiran", 12345678907L, "Savings", 55000.0, "Mumbai",
				"Maharashtra"));

		map.put(108, new Bank(108, "Canara", "Pune", "CNRB0001234", "Rohit", 12345678908L, "Salary", 70000.0, "Pune",
				"Maharashtra"));

		map.put(109, new Bank(109, "Union Bank", "Sangli", "UBIN0001234", "Pooja", 12345678909L, "Current", 30000.0,
				"Sangli", "Maharashtra"));

		map.put(110, new Bank(110, "IDBI", "Kolhapur", "IBKL0001234", "Ajay", 12345678910L, "Savings", 90000.0,
				"Kolhapur", "Maharashtra"));

		// Display all Bank objects

		// map.forEach((key, value) -> System.out.println(key + " : " + value));

		// Find Bank with Highest Balance using Java 8 Streams

//		Optional<Bank> highestBalance = map.values()
//				.stream()
//				.max(Comparator.comparingDouble
//						(Bank::getBalance));
//
//		highestBalance.ifPresent(System.out::println);

		// Find Bank with Lowest Balance using Java 8 Streams

//		Optional<Bank> lowestBalance = map.values()
//				.stream()
//				.min(Comparator.comparingDouble
//						(Bank::getBalance));
//
//		lowestBalance.ifPresent(System.out::println);

		// Find Second-Highest Bank Balance Using Java 8 Streams

//		Optional<Double> secondHighestBalance = 
//				map.values()
//				.stream()
//				.map(Bank::getBalance)
//				.distinct()
//				.sorted(Comparator.reverseOrder())
//				.skip(1)
//				.findFirst();
//
//		secondHighestBalance.ifPresent(System.out::println);

		// use distinct() before sorted() when finding the second-highest salary or
		// balance

//		Optional<Bank> secondHighestBank = map.values()
//		        .stream()
//		        .sorted(Comparator.comparingDouble(Bank::getBalance)
//		                .reversed())
//		        .skip(1)
//		        .findFirst();
//
//		secondHighestBank.ifPresent(System.out::println);

		// Sort Banks by Balance Ascending Using Java 8 Streams

//		map.values()
//		   .stream()
//		   .sorted(Comparator.comparingDouble(Bank::getBalance))
//		   .forEach(System.out::println);

		// Sort Banks by Balance Descending

//		map.values()
//		   .stream()
//		   .sorted(Comparator.comparingDouble(Bank::getBalance)
//		           .reversed())
//		   .forEach(System.out::println);

		// Find Average Bank Balance City-Wise Using Java 8 Streams

//		Map<String, Double> averageBalanceCityWise = 
//				map.values()
//				.stream()
//				.collect(Collectors.groupingBy
//						(Bank::getCity, Collectors.averagingDouble
//								(Bank::getBalance)));
//
//		averageBalanceCityWise.forEach((city, average) -> 
//		System.out.println(city + " : " + average));

		// Find Banks Having Balance Greater Than ₹50,000 Using Java 8 Streams
		
//		map.values()
//		   .stream()
//		   .filter(bank -> bank.getBalance() > 50000)
//		   .forEach(System.out::println);
		
		// Count Banks Having Balance Greater Than ₹50,000
		
		long count = map.values()
		        .stream()
		        .filter(bank -> bank.getBalance() > 50000)
		        .count();

		System.out.println("Total Banks: " + count);
		
		
	}
}
